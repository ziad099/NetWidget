package com.ziad.netwidget;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.widget.RemoteViews;

public class NetWidgetProvider extends AppWidgetProvider {

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] ids) {
        for (int id : ids) {
            RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_layout);

            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.android.phone", "com.android.phone.settings.RadioInfo"));
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            Intent fallback = new Intent(Settings.ACTION_DATA_ROAMING_SETTINGS);
            fallback.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

            Intent chosen = fallback;
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                chosen = intent;
            }

            PendingIntent pending = PendingIntent.getActivity(
                    context, 0, chosen,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            views.setOnClickPendingIntent(R.id.widget_root, pending);
            manager.updateAppWidget(id, views);
        }
    }
}
