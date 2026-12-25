package defpackage;

import android.content.SharedPreferences;
import android.os.Looper;
import java.util.HashSet;
import java.util.Iterator;
public final class nwf {
    public static final pr6 i = new pr6("FeatureUsageAnalytics", null);
    public static final String j = "21.4.0";
    public static nwf k;
    public final mxe a;
    public final SharedPreferences b;
    public final String c;
    public long h;
    public final HashSet f = new HashSet();
    public final HashSet g = new HashSet();
    public final rp9 e = new rp9(Looper.getMainLooper(), (byte) 3);
    public final w3e d = new w3e(this, (byte) 4);

    public nwf(SharedPreferences sharedPreferences, mxe mxeVar, String str) {
        this.b = sharedPreferences;
        this.a = mxeVar;
        this.c = str;
    }

    public static void a(osf osfVar) {
        nwf nwfVar;
        if (mxe.j && (nwfVar = k) != null) {
            SharedPreferences sharedPreferences = nwfVar.b;
            String num = Integer.toString(osfVar.a);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            String i2 = y50.i("feature_usage_timestamp_reported_feature_", num);
            if (!sharedPreferences.contains(i2)) {
                i2 = y50.i("feature_usage_timestamp_detected_feature_", num);
            }
            edit.putLong(i2, System.currentTimeMillis()).apply();
            nwfVar.f.add(osfVar);
            nwfVar.e.post(nwfVar.d);
        }
    }

    public static osf b(String str) {
        try {
            switch (Integer.parseInt(str)) {
                case 0:
                    break;
                case 1:
                    return osf.CAF_CAST_BUTTON;
                case 2:
                    return osf.CAF_EXPANDED_CONTROLLER;
                case 3:
                    return osf.CAF_MINI_CONTROLLER;
                case 4:
                    return osf.CAF_CONTAINER_CONTROLLER;
                case 5:
                    return osf.CAST_CONTEXT;
                case 6:
                    return osf.IMAGE_CACHE;
                case 7:
                    return osf.IMAGE_PICKER;
                case 8:
                    return osf.AD_BREAK_PARSER;
                case 9:
                    return osf.UI_STYLE;
                case 10:
                    return osf.HARDWARE_VOLUME_BUTTON;
                case 11:
                    return osf.NON_CAST_DEVICE_PROVIDER;
                case 12:
                    return osf.PAUSE_CONTROLLER;
                case 13:
                    return osf.SEEK_CONTROLLER;
                case 14:
                    return osf.STREAM_VOLUME;
                case 15:
                    return osf.UI_MEDIA_CONTROLLER;
                case 16:
                    return osf.PLAYBACK_RATE_CONTROLLER;
                case 17:
                    return osf.PRECACHE;
                case 18:
                    return osf.INSTRUCTIONS_VIEW;
                case 19:
                    return osf.OPTION_SUSPEND_SESSIONS_WHEN_BACKGROUNDED;
                case 20:
                    return osf.OPTION_STOP_RECEIVER_APPLICATION_WHEN_ENDING_SESSION;
                case 21:
                    return osf.OPTION_DISABLE_DISCOVERY_AUTOSTART;
                case 22:
                    return osf.OPTION_DISABLE_ANALYTICS_LOGGING;
                case 23:
                    return osf.OPTION_PHYSICAL_VOLUME_BUTTONS_WILL_CONTROL_DEVICE_VOLUME;
                case 24:
                    return osf.CAF_EXPANDED_CONTROLLER_HIDE_STREAM_POSITION_CONTROLS_FOR_LIVE_CONTENT;
                case 25:
                    return osf.CAF_EXPANDED_CONTROLLER_WITH_LIVE_CONTENT;
                case 26:
                    return osf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_OPTIONS;
                case 27:
                    return osf.REMOTE_MEDIA_CLIENT_QUEUE_LOAD_ITEMS_WITH_OPTIONS;
                case 28:
                    return osf.REMOTE_MEDIA_CLIENT_LOAD_MEDIA_WITH_LOAD_REQUEST_DATA;
                case 29:
                    return osf.LAUNCH_OPTION_ANDROID_RECEIVER_COMPATIBLE;
                case 30:
                    return osf.CAST_CONTEXT_SET_LAUNCH_CREDENTIALS_DATA;
                case 31:
                    return osf.START_DISCOVERY_AFTER_FIRST_TAP_ON_CAST_BUTTON;
                case 32:
                    return osf.CAST_UNAVAILABLE_BUTTON_VISIBLE;
                case 33:
                    return osf.CAST_DEFAULT_MEDIA_ROUTER_DIALOG;
                case 34:
                    return osf.CAST_CUSTOM_MEDIA_ROUTER_DIALOG;
                case 35:
                    return osf.CAST_OUTPUT_SWITCHER_ENABLED;
                case 36:
                    return osf.CAST_TRANSFER_TO_LOCAL_ENABLED;
                case 37:
                    return osf.CAST_BUTTON_IS_TRIGGERED_DEFAULT_CAST_DIALOG_FALSE;
                case 38:
                    return osf.CAST_BUTTON_DELEGATE;
                case 39:
                    return osf.CAST_BUTTON_DELEGATE_PRESENT_LNA_PERMISSION_CUSTOM_DIALOG;
                case 40:
                    return osf.CAST_BUTTON_DELEGATE_PRESENT_CAST_STATE_CUSTOM_DIALOG;
                case 41:
                    return osf.CAST_TRANSFER_TO_LOCAL_USED;
                case 42:
                    return osf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 43:
                    return osf.MEDIA_REQUEST_ITEM_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 44:
                    return osf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_TO_STRING;
                case 45:
                    return osf.HLS_SEGMENT_MAP_HLS_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 46:
                    return osf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_TO_STRING;
                case 47:
                    return osf.HLS_VIDEO_SEGMENT_MAP_HLS_VIDEO_SEGMENT_FORMAT_STRING_TO_ENUM;
                case 48:
                    return osf.CAST_SLIDER_SET_AD_BLOCK_POSITIONS;
                case 49:
                    return osf.CAF_NOTIFICATION_SERVICE;
                case 50:
                    return osf.HARDWARE_VOLUME_BUTTON_PRESS;
                case 51:
                    return osf.CAST_SDK_DEFAULT_DEVICE_DIALOG;
                case 52:
                    return osf.CAST_SDK_CUSTOM_DEVICE_DIALOG;
                case 53:
                    return osf.PERSISTENT_CAST_BUTTON_DISCOVERY_DISABLED_WITH_CONFLICT_TYPES;
                case 54:
                    return osf.CAST_DEVICE_DIALOG_FACTORY_INSTANTIATED;
                case 55:
                    return osf.CAF_MEDIA_NOTIFICATION_PROXY;
                default:
                    return null;
            }
        } catch (NumberFormatException unused) {
        }
        return osf.DEVELOPER_FEATURE_FLAG_UNKNOWN;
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
