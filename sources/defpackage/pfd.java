package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class pfd extends hh0 {
    public final byte q;

    public pfd(gdd gddVar, byte b) {
        super(m50.a, gddVar);
        this.q = b;
    }

    @Override
    public final void a(tj9 tj9Var) {
        a(tj9Var);
    }

    @Override
    public final tj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(n35 n35Var) {
        switch (this.q) {
            case 0:
                jfd jfdVar = (jfd) n35Var;
                tfd tfdVar = (tfd) jfdVar.k();
                mfd mfdVar = new mfd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = jfdVar.F;
                Parcel e = tfdVar.e();
                int i = gfd.a;
                e.writeStrongBinder(mfdVar);
                gfd.c(e, googleSignInOptions);
                tfdVar.f(e, 102);
                return;
            default:
                jfd jfdVar2 = (jfd) n35Var;
                tfd tfdVar2 = (tfd) jfdVar2.k();
                mfd mfdVar2 = new mfd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = jfdVar2.F;
                Parcel e2 = tfdVar2.e();
                int i2 = gfd.a;
                e2.writeStrongBinder(mfdVar2);
                gfd.c(e2, googleSignInOptions2);
                tfdVar2.f(e2, 103);
                return;
        }
    }
}
