package defpackage;

import android.os.Bundle;
public abstract class k13 {
    public final Bundle a;
    public final Bundle b;
    public final i13 c;

    public k13(Bundle bundle, Bundle bundle2, i13 i13Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = i13Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
