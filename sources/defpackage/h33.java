package defpackage;

import android.os.Bundle;
public abstract class h33 {
    public final Bundle a;
    public final Bundle b;
    public final f33 c;

    public h33(Bundle bundle, Bundle bundle2, f33 f33Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = f33Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
