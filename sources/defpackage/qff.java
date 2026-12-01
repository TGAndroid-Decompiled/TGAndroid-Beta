package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class qff {
    public static final ph6 i = new ph6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static qff k;
    public final pge a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final ud9 e = new ud9(Looper.getMainLooper(), (byte) 3);
    public final zmd d = new zmd(this, (byte) 4);

    public qff(SharedPreferences sharedPreferences, pge pgeVar, String str) {
        this.b = sharedPreferences;
        this.a = pgeVar;
        this.c = str;
    }

    public static void a(sbf sbfVar) {
        qff qffVar;
        if (pge.j && (qffVar = k) != null) {
            SharedPreferences sharedPreferences = qffVar.b;
            String num = Integer.toString(sbfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = m00.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = m00.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            qffVar.f.add(sbfVar);
            qffVar.e.post(qffVar.d);
        }
    }

    public static sbf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return sbf.CAF_CAST_BUTTON;
                case 2:
                    return sbf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return sbf.CAF_MINI_CONTROLLER;
                case 4:
                    return sbf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return sbf.CAST_CONTEXT;
                case 6:
                    return sbf.IMAGE_CACHE;
                case 7:
                    return sbf.IMAGE_PICKER;
                case 8:
                    return sbf.AD_BREAK_PARSER;
                case 9:
                    return sbf.UI_STYLE;
                case 10:
                    return sbf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return sbf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return sbf.PAUSE_CONTROLLER;
                case 13:
                    return sbf.SEEK_CONTROLLER;
                case 14:
                    return sbf.STREAM_VOLUME;
                case 15:
                    return sbf.UI_MEDIA_CONTROLLER;
                case 16:
                    return sbf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return sbf.PRECACHE;
                case 18:
                    return sbf.INSTRUCTIONS_VIEW;
                case 19:
                    return sbf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return sbf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return sbf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return sbf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return sbf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return sbf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return sbf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return sbf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return sbf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return sbf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return sbf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return sbf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return sbf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return sbf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return sbf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return sbf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return sbf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return sbf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return sbf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return sbf.CAST_BUTTON_DELEGATE;
                case 39:
                    return sbf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return sbf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return sbf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return sbf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return sbf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return sbf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return sbf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return sbf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return sbf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return sbf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return sbf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return sbf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return sbf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return sbf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return sbf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return sbf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return sbf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return sbf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
