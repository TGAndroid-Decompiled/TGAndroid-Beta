package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class oef {
    public static final rg6 i = new rg6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static oef k;
    public final mfe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final qc9 e = new qc9(Looper.getMainLooper(), (byte) 3);
    public final ixd d = new ixd(this, (byte) 2);

    public oef(SharedPreferences sharedPreferences, mfe mfeVar, String str) {
        this.b = sharedPreferences;
        this.a = mfeVar;
        this.c = str;
    }

    public static void a(qaf qafVar) {
        oef oefVar;
        if (mfe.j && (oefVar = k) != null) {
            SharedPreferences sharedPreferences = oefVar.b;
            String num = Integer.toString(qafVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = b00.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = b00.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            oefVar.f.add(qafVar);
            oefVar.e.post(oefVar.d);
        }
    }

    public static qaf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return qaf.CAF_CAST_BUTTON;
                case 2:
                    return qaf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return qaf.CAF_MINI_CONTROLLER;
                case 4:
                    return qaf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return qaf.CAST_CONTEXT;
                case 6:
                    return qaf.IMAGE_CACHE;
                case 7:
                    return qaf.IMAGE_PICKER;
                case 8:
                    return qaf.AD_BREAK_PARSER;
                case 9:
                    return qaf.UI_STYLE;
                case 10:
                    return qaf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return qaf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return qaf.PAUSE_CONTROLLER;
                case 13:
                    return qaf.SEEK_CONTROLLER;
                case 14:
                    return qaf.STREAM_VOLUME;
                case 15:
                    return qaf.UI_MEDIA_CONTROLLER;
                case 16:
                    return qaf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return qaf.PRECACHE;
                case 18:
                    return qaf.INSTRUCTIONS_VIEW;
                case 19:
                    return qaf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return qaf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return qaf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return qaf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return qaf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return qaf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return qaf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return qaf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return qaf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return qaf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return qaf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return qaf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return qaf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return qaf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return qaf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return qaf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return qaf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return qaf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return qaf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return qaf.CAST_BUTTON_DELEGATE;
                case 39:
                    return qaf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return qaf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return qaf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return qaf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return qaf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return qaf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return qaf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return qaf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return qaf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return qaf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return qaf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return qaf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return qaf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return qaf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return qaf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return qaf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return qaf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return qaf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
