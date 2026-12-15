package defpackage;

import android.os.Bundle;
public abstract class u33 {
    public final Bundle a;
    public final Bundle b;
    public final s33 c;

    public u33(Bundle bundle, Bundle bundle2, s33 s33Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = s33Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
