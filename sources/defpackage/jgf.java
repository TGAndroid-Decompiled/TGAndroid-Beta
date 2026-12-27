package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class jgf extends cj0 {
    public final byte q;

    public jgf(xdf xdfVar, byte b) {
        super(h70.a, xdfVar);
        this.q = b;
    }

    @Override
    public final void a(qv9 qv9Var) {
        a(qv9Var);
    }

    @Override
    public final qv9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(sb5 sb5Var) {
        switch (this.q) {
            case 0:
                dgf dgfVar = (dgf) sb5Var;
                ngf ngfVar = (ngf) dgfVar.k();
                ggf ggfVar = new ggf(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = dgfVar.F;
                Parcel e = ngfVar.e();
                int i = agf.a;
                e.writeStrongBinder(ggfVar);
                agf.c(e, googleSignInOptions);
                ngfVar.f(e, 102);
                return;
            default:
                dgf dgfVar2 = (dgf) sb5Var;
                ngf ngfVar2 = (ngf) dgfVar2.k();
                ggf ggfVar2 = new ggf(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = dgfVar2.F;
                Parcel e2 = ngfVar2.e();
                int i2 = agf.a;
                e2.writeStrongBinder(ggfVar2);
                agf.c(e2, googleSignInOptions2);
                ngfVar2.f(e2, 103);
                return;
        }
    }
}
