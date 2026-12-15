package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class alf {
    public static final cl6 i = new cl6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static alf k;
    public final zle a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final bi9 e = new bi9(Looper.getMainLooper(), (byte) 3);
    public final v3e d = new v3e(this, (byte) 3);

    public alf(SharedPreferences sharedPreferences, zle zleVar, String str) {
        this.b = sharedPreferences;
        this.a = zleVar;
        this.c = str;
    }

    public static void a(chf chfVar) {
        alf alfVar;
        if (zle.j && (alfVar = k) != null) {
            SharedPreferences sharedPreferences = alfVar.b;
            String num = Integer.toString(chfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String j2 = o40.j("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(j2)) {
                j2 = o40.j("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(j2, System.currentTimeMillis()).apply();
            alfVar.f.add(chfVar);
            alfVar.e.post(alfVar.d);
        }
    }

    public static chf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return chf.CAF_CAST_BUTTON;
                case 2:
                    return chf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return chf.CAF_MINI_CONTROLLER;
                case 4:
                    return chf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return chf.CAST_CONTEXT;
                case 6:
                    return chf.IMAGE_CACHE;
                case 7:
                    return chf.IMAGE_PICKER;
                case 8:
                    return chf.AD_BREAK_PARSER;
                case 9:
                    return chf.UI_STYLE;
                case 10:
                    return chf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return chf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return chf.PAUSE_CONTROLLER;
                case 13:
                    return chf.SEEK_CONTROLLER;
                case 14:
                    return chf.STREAM_VOLUME;
                case 15:
                    return chf.UI_MEDIA_CONTROLLER;
                case 16:
                    return chf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return chf.PRECACHE;
                case 18:
                    return chf.INSTRUCTIONS_VIEW;
                case 19:
                    return chf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return chf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return chf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return chf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return chf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return chf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return chf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return chf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return chf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return chf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return chf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return chf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return chf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return chf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return chf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return chf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return chf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return chf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return chf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return chf.CAST_BUTTON_DELEGATE;
                case 39:
                    return chf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return chf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return chf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return chf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return chf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return chf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return chf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return chf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return chf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return chf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return chf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return chf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return chf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return chf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return chf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return chf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return chf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return chf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
