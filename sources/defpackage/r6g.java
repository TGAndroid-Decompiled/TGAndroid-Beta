package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class r6g extends ji0 {
    public final byte q;

    public r6g(h4g h4gVar, byte b) {
        super(s60.a, h4gVar);
        this.q = b;
    }

    @Override
    public final void a(km9 km9Var) {
        a(km9Var);
    }

    @Override
    public final km9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(p75 p75Var) {
        switch (this.q) {
            case 0:
                l6g l6gVar = (l6g) p75Var;
                v6g v6gVar = (v6g) l6gVar.k();
                o6g o6gVar = new o6g(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = l6gVar.F;
                Parcel e = v6gVar.e();
                int i = i6g.a;
                e.writeStrongBinder(o6gVar);
                i6g.c(e, googleSignInOptions);
                v6gVar.f(e, 102);
                return;
            default:
                l6g l6gVar2 = (l6g) p75Var;
                v6g v6gVar2 = (v6g) l6gVar2.k();
                o6g o6gVar2 = new o6g(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = l6gVar2.F;
                Parcel e2 = v6gVar2.e();
                int i2 = i6g.a;
                e2.writeStrongBinder(o6gVar2);
                i6g.c(e2, googleSignInOptions2);
                v6gVar2.f(e2, 103);
                return;
        }
    }
}
