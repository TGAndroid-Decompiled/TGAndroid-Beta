package defpackage;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
public final class o45 implements sj9 {
    public final Status a;
    public final GoogleSignInAccount b;

    public o45(GoogleSignInAccount googleSignInAccount, Status status) {
        this.b = googleSignInAccount;
        this.a = status;
    }

    @Override
    public final Status a() {
        return this.a;
    }
}
