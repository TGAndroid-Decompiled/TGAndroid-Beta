package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class lof {
    public static final ql6 i = new ql6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static lof k;
    public final jpe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 4);

    public lof(SharedPreferences sharedPreferences, jpe jpeVar, String str) {
        this.b = sharedPreferences;
        this.a = jpeVar;
        this.c = str;
    }

    public static void a(nkf nkfVar) {
        lof lofVar;
        if (jpe.j && (lofVar = k) != null) {
            SharedPreferences sharedPreferences = lofVar.b;
            String num = Integer.toString(nkfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(j2)) {
                j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(j2, System.currentTimeMillis()).apply();
            lofVar.f.add(nkfVar);
            lofVar.e.post(lofVar.d);
        }
    }

    public static nkf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return nkf.CAF_CAST_BUTTON;
                case 2:
                    return nkf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return nkf.CAF_MINI_CONTROLLER;
                case 4:
                    return nkf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return nkf.CAST_CONTEXT;
                case 6:
                    return nkf.IMAGE_CACHE;
                case 7:
                    return nkf.IMAGE_PICKER;
                case 8:
                    return nkf.AD_BREAK_PARSER;
                case 9:
                    return nkf.UI_STYLE;
                case 10:
                    return nkf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return nkf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return nkf.PAUSE_CONTROLLER;
                case 13:
                    return nkf.SEEK_CONTROLLER;
                case 14:
                    return nkf.STREAM_VOLUME;
                case 15:
                    return nkf.UI_MEDIA_CONTROLLER;
                case 16:
                    return nkf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return nkf.PRECACHE;
                case 18:
                    return nkf.INSTRUCTIONS_VIEW;
                case 19:
                    return nkf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return nkf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return nkf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return nkf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return nkf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return nkf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return nkf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return nkf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return nkf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return nkf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return nkf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return nkf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return nkf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return nkf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return nkf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return nkf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return nkf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return nkf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return nkf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return nkf.CAST_BUTTON_DELEGATE;
                case 39:
                    return nkf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return nkf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return nkf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return nkf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return nkf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return nkf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return nkf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return nkf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return nkf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return nkf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return nkf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return nkf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return nkf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return nkf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return nkf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return nkf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return nkf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return nkf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
