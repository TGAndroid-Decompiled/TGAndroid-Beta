package defpackage;

import android.os.Bundle;
public abstract class t53 {
    public final Bundle a;
    public final Bundle b;
    public final r53 c;

    public t53(Bundle bundle, Bundle bundle2, r53 r53Var) {
        this.a = bundle;
        this.b = bundle2;
        this.c = r53Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
