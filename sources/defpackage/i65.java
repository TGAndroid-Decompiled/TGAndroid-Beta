package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class i65 implements em9 {
    public final Status a;
    public final GoogleSignInAccount b;

    public i65(GoogleSignInAccount googleSignInAccount, Status status) {
        this.b = googleSignInAccount;
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }
}
