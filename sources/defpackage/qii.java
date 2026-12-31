package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class qii {
    public static final ii6 i = new ii6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static qii k;
    public final rjh a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final od9 e = new od9(Looper.getMainLooper(), (byte) 3);
    public final cgg d = new cgg(this, (byte) 10);

    public qii(SharedPreferences sharedPreferences, rjh rjhVar, String str) {
        this.b = sharedPreferences;
        this.a = rjhVar;
        this.c = str;
    }

    public static void a(sei seiVar) {
        qii qiiVar;
        if (rjh.j && (qiiVar = k) != null) {
            SharedPreferences sharedPreferences = qiiVar.b;
            String num = Integer.toString(seiVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = c50.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = c50.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            qiiVar.f.add(seiVar);
            qiiVar.e.post(qiiVar.d);
        }
    }

    public static sei b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return sei.CAF_CAST_BUTTON;
                case 2:
                    return sei.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return sei.CAF_MINI_CONTROLLER;
                case 4:
                    return sei.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return sei.CAST_CONTEXT;
                case 6:
                    return sei.IMAGE_CACHE;
                case 7:
                    return sei.IMAGE_PICKER;
                case 8:
                    return sei.AD_BREAK_PARSER;
                case 9:
                    return sei.UI_STYLE;
                case 10:
                    return sei.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return sei.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return sei.PAUSE_CONTROLLER;
                case 13:
                    return sei.SEEK_CONTROLLER;
                case 14:
                    return sei.STREAM_VOLUME;
                case 15:
                    return sei.UI_MEDIA_CONTROLLER;
                case 16:
                    return sei.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return sei.PRECACHE;
                case 18:
                    return sei.INSTRUCTIONS_VIEW;
                case 19:
                    return sei.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return sei.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return sei.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return sei.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return sei.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return sei.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return sei.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return sei.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return sei.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return sei.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return sei.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return sei.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return sei.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return sei.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return sei.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return sei.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return sei.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return sei.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return sei.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return sei.CAST_BUTTON_DELEGATE;
                case 39:
                    return sei.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return sei.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return sei.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return sei.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return sei.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return sei.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return sei.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return sei.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return sei.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return sei.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return sei.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return sei.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return sei.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return sei.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return sei.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return sei.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return sei.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return sei.DEVELOPER_FEATURE_FLAG_UNKNOWN;
    }

    public final void c(HashSet hashSet) {
        if (hashSet.isEmpty()) {
            return;
        }
        SharedPreferences.Editor edit = this.b.edit();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }
}
