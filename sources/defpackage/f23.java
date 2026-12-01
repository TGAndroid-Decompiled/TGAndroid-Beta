package defpackage;

import android.os.Bundle;
public abstract class f23 {
    public final Bundle a;
    public final Bundle b;
    public final d23 c;

    public f23(Bundle bundle, Bundle bundle2, d23 d23Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = d23Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
