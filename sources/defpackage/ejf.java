package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class ejf {
    public static final ek6 i = new ek6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static ejf k;
    public final bke a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final eh9 e = new eh9(Looper.getMainLooper(), (byte) 3);
    public final y1e d = new y1e(this, (byte) 3);

    public ejf(SharedPreferences sharedPreferences, bke bkeVar, String str) {
        this.b = sharedPreferences;
        this.a = bkeVar;
        this.c = str;
    }

    public static void a(gff gffVar) {
        ejf ejfVar;
        if (bke.j && (ejfVar = k) != null) {
            SharedPreferences sharedPreferences = ejfVar.b;
            String num = Integer.toString(gffVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = k10.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = k10.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            ejfVar.f.add(gffVar);
            ejfVar.e.post(ejfVar.d);
        }
    }

    public static gff b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return gff.CAF_CAST_BUTTON;
                case 2:
                    return gff.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return gff.CAF_MINI_CONTROLLER;
                case 4:
                    return gff.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return gff.CAST_CONTEXT;
                case 6:
                    return gff.IMAGE_CACHE;
                case 7:
                    return gff.IMAGE_PICKER;
                case 8:
                    return gff.AD_BREAK_PARSER;
                case 9:
                    return gff.UI_STYLE;
                case 10:
                    return gff.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return gff.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return gff.PAUSE_CONTROLLER;
                case 13:
                    return gff.SEEK_CONTROLLER;
                case 14:
                    return gff.STREAM_VOLUME;
                case 15:
                    return gff.UI_MEDIA_CONTROLLER;
                case 16:
                    return gff.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return gff.PRECACHE;
                case 18:
                    return gff.INSTRUCTIONS_VIEW;
                case 19:
                    return gff.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return gff.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return gff.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return gff.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return gff.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return gff.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return gff.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return gff.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return gff.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return gff.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return gff.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return gff.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return gff.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return gff.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return gff.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return gff.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return gff.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return gff.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return gff.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return gff.CAST_BUTTON_DELEGATE;
                case 39:
                    return gff.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return gff.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return gff.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return gff.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return gff.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return gff.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return gff.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return gff.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return gff.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return gff.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return gff.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return gff.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return gff.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return gff.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return gff.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return gff.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return gff.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return gff.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
