package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class lif {
    public static final zi6 i = new zi6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static lif k;
    public final jje a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ag9 e = new ag9(Looper.getMainLooper(), (byte) 3);
    public final f1e d = new f1e(this, (byte) 3);

    public lif(SharedPreferences sharedPreferences, jje jjeVar, String str) {
        this.b = sharedPreferences;
        this.a = jjeVar;
        this.c = str;
    }

    public static void a(nef nefVar) {
        lif lifVar;
        if (jje.j && (lifVar = k) != null) {
            SharedPreferences sharedPreferences = lifVar.b;
            String num = Integer.toString(nefVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = f10.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = f10.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            lifVar.f.add(nefVar);
            lifVar.e.post(lifVar.d);
        }
    }

    public static nef b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return nef.CAF_CAST_BUTTON;
                case 2:
                    return nef.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return nef.CAF_MINI_CONTROLLER;
                case 4:
                    return nef.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return nef.CAST_CONTEXT;
                case 6:
                    return nef.IMAGE_CACHE;
                case 7:
                    return nef.IMAGE_PICKER;
                case 8:
                    return nef.AD_BREAK_PARSER;
                case 9:
                    return nef.UI_STYLE;
                case 10:
                    return nef.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return nef.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return nef.PAUSE_CONTROLLER;
                case 13:
                    return nef.SEEK_CONTROLLER;
                case 14:
                    return nef.STREAM_VOLUME;
                case 15:
                    return nef.UI_MEDIA_CONTROLLER;
                case 16:
                    return nef.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return nef.PRECACHE;
                case 18:
                    return nef.INSTRUCTIONS_VIEW;
                case 19:
                    return nef.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return nef.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return nef.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return nef.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return nef.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return nef.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return nef.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return nef.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return nef.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return nef.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return nef.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return nef.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return nef.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return nef.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return nef.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return nef.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return nef.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return nef.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return nef.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return nef.CAST_BUTTON_DELEGATE;
                case 39:
                    return nef.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return nef.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return nef.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return nef.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return nef.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return nef.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return nef.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return nef.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return nef.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return nef.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return nef.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return nef.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return nef.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return nef.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return nef.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return nef.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return nef.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return nef.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
