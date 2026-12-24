package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
public abstract class fae {
    public static final pg4[] a = {new pg4("app_client", 4), new pg4("carrier_auth", 1), new pg4("wear3_oem_companion", 1), new pg4("wear_consent", 2), new pg4("wear_consent_recordoptin", 1), new pg4("wear_consent_supervised", 1), new pg4("wear_fast_pair_account_key_sync", 1), new pg4("wear_get_related_configs", 1), new pg4("wear_get_node_id", 1), new pg4("wear_retry_connection", 1), new pg4("wear_set_cloud_sync_setting_by_node", 1), new pg4("wear_update_config", 1), new pg4("wear_update_connection_retry_strategy", 1), new pg4("wearable_services", 1)};

    public static Parcelable a(String str, Bundle bundle) {
        ClassLoader classLoader = fae.class.getClassLoader();
        zkf.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            return null;
        }
        bundle2.setClassLoader(classLoader);
        return bundle2.getParcelable(str);
    }

    public static void b(Bundle bundle, Bundle bundle2) {
        if (bundle != null && bundle2 != null) {
            Parcelable a2 = a("MapOptions", bundle);
            if (a2 != null) {
                c(bundle2, "MapOptions", a2);
            }
            Parcelable a3 = a("StreetViewPanoramaOptions", bundle);
            if (a3 != null) {
                c(bundle2, "StreetViewPanoramaOptions", a3);
            }
            Parcelable a4 = a("camera", bundle);
            if (a4 != null) {
                c(bundle2, "camera", a4);
            }
            if (bundle.containsKey("position")) {
                bundle2.putString("position", bundle.getString("position"));
            }
            if (bundle.containsKey("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT")) {
                bundle2.putBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", bundle.getBoolean("com.google.android.wearable.compat.extra.LOWBIT_AMBIENT", false));
            }
        }
    }

    public static void c(Bundle bundle, String str, Parcelable parcelable) {
        ClassLoader classLoader = fae.class.getClassLoader();
        zkf.h(classLoader);
        bundle.setClassLoader(classLoader);
        Bundle bundle2 = bundle.getBundle("map_state");
        if (bundle2 == null) {
            bundle2 = new Bundle();
        }
        bundle2.setClassLoader(classLoader);
        bundle2.putParcelable(str, parcelable);
        bundle.putBundle("map_state", bundle2);
    }
}
