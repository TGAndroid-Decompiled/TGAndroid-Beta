package defpackage;

import android.os.Bundle;
import android.os.Parcelable;
public abstract class ujg {
    public static final sc4 a;
    public static final sc4 b;
    public static final sc4[] c;

    static {
        sc4 sc4Var = new sc4("GET_CREDENTIAL", 1L);
        a = sc4Var;
        sc4 sc4Var2 = new sc4("CREDENTIAL_REGISTRY", 1L);
        sc4 sc4Var3 = new sc4("CLEAR_REGISTRY", 2L);
        sc4 sc4Var4 = new sc4("CLEAR_CREATION_OPTIONS", 1L);
        sc4 sc4Var5 = new sc4("CLEAR_CREDENTIAL_STATE", 1L);
        sc4 sc4Var6 = new sc4("CREATE_CREDENTIAL", 3L);
        b = sc4Var6;
        c = new sc4[]{sc4Var, sc4Var2, sc4Var3, sc4Var4, sc4Var5, sc4Var6, new sc4("REGISTER_CREATION_OPTIONS", 1L), new sc4("REGISTER_EXPORT", 1L), new sc4("IMPORT_CREDENTIALS", 1L), new sc4("SIGNAL_CREDENTIAL_STATE", 1L), new sc4("CLEAR_EXPORT", 1L), new sc4("IMPORT_CREDENTIALS_FOR_DEVICE_SETUP", 3L), new sc4("EXPORT_CREDENTIALS_TO_DEVICE_SETUP", 3L), new sc4("GET_CREDENTIAL_TRANSFER_CAPABILITIES", 3L)};
    }

    public static Parcelable a(String str, Bundle bundle) {
        ClassLoader classLoader = ujg.class.getClassLoader();
        dvh.h(classLoader);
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
        ClassLoader classLoader = ujg.class.getClassLoader();
        dvh.h(classLoader);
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
