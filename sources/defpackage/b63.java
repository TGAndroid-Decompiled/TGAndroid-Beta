package defpackage;

import android.os.Bundle;
public abstract class b63 {
    public final Bundle a;
    public final Bundle b;
    public final z53 c;

    public b63(Bundle bundle, Bundle bundle2, z53 z53Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = z53Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
