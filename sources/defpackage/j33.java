package defpackage;

import android.os.Bundle;
public abstract class j33 {
    public final Bundle a;
    public final Bundle b;
    public final h33 c;

    public j33(Bundle bundle, Bundle bundle2, h33 h33Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = h33Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
