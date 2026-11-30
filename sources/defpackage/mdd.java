package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class mdd extends jg0 {
    public final byte q;

    public mdd(dbd dbdVar, byte b) {
        super(p40.a, dbdVar);
        this.q = b;
    }

    @Override
    public final void a(zh9 zh9Var) {
        a(zh9Var);
    }

    @Override
    public final zh9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(v15 v15Var) {
        switch (this.q) {
            case 0:
                gdd gddVar = (gdd) v15Var;
                qdd qddVar = (qdd) gddVar.k();
                jdd jddVar = new jdd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = gddVar.F;
                Parcel e = qddVar.e();
                int i = ddd.a;
                e.writeStrongBinder(jddVar);
                ddd.c(e, googleSignInOptions);
                qddVar.f(e, 102);
                return;
            default:
                gdd gddVar2 = (gdd) v15Var;
                qdd qddVar2 = (qdd) gddVar2.k();
                jdd jddVar2 = new jdd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = gddVar2.F;
                Parcel e2 = qddVar2.e();
                int i2 = ddd.a;
                e2.writeStrongBinder(jddVar2);
                ddd.c(e2, googleSignInOptions2);
                qddVar2.f(e2, 103);
                return;
        }
    }
}
