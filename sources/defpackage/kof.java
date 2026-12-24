package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class kof {
    public static final ql6 i = new ql6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static kof k;
    public final jpe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final yj9 e = new yj9(Looper.getMainLooper(), (byte) 3);
    public final uvd d = new uvd(this, (byte) 4);

    public kof(SharedPreferences sharedPreferences, jpe jpeVar, String str) {
        this.b = sharedPreferences;
        this.a = jpeVar;
        this.c = str;
    }

    public static void a(mkf mkfVar) {
        kof kofVar;
        if (jpe.j && (kofVar = k) != null) {
            SharedPreferences sharedPreferences = kofVar.b;
            String num = Integer.toString(mkfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(j2)) {
                j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(j2, System.currentTimeMillis()).apply();
            kofVar.f.add(mkfVar);
            kofVar.e.post(kofVar.d);
        }
    }

    public static mkf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return mkf.CAF_CAST_BUTTON;
                case 2:
                    return mkf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return mkf.CAF_MINI_CONTROLLER;
                case 4:
                    return mkf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return mkf.CAST_CONTEXT;
                case 6:
                    return mkf.IMAGE_CACHE;
                case 7:
                    return mkf.IMAGE_PICKER;
                case 8:
                    return mkf.AD_BREAK_PARSER;
                case 9:
                    return mkf.UI_STYLE;
                case 10:
                    return mkf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return mkf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return mkf.PAUSE_CONTROLLER;
                case 13:
                    return mkf.SEEK_CONTROLLER;
                case 14:
                    return mkf.STREAM_VOLUME;
                case 15:
                    return mkf.UI_MEDIA_CONTROLLER;
                case 16:
                    return mkf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return mkf.PRECACHE;
                case 18:
                    return mkf.INSTRUCTIONS_VIEW;
                case 19:
                    return mkf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return mkf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return mkf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return mkf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return mkf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return mkf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return mkf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return mkf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return mkf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return mkf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return mkf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return mkf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return mkf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return mkf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return mkf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return mkf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return mkf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return mkf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return mkf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return mkf.CAST_BUTTON_DELEGATE;
                case 39:
                    return mkf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return mkf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return mkf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return mkf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return mkf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return mkf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return mkf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return mkf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return mkf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return mkf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return mkf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return mkf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return mkf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return mkf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return mkf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return mkf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return mkf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return mkf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
