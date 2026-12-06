package defpackage;

import android.os.Bundle;
public abstract class d33 {
    public final Bundle a;
    public final Bundle b;
    public final b33 c;

    public d33(Bundle bundle, Bundle bundle2, b33 b33Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = b33Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
