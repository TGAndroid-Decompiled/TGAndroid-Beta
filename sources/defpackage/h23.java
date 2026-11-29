package defpackage;

import android.os.Bundle;
public abstract class h23 {
    public final Bundle a;
    public final Bundle b;
    public final f23 c;

    public h23(Bundle bundle, Bundle bundle2, f23 f23Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = f23Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
