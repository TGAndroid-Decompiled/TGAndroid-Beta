package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class bkd extends th0 {
    public final byte q;

    public bkd(rhd rhdVar, byte b) {
        super(y50.a, rhdVar);
        this.q = b;
    }

    @Override
    public final void a(gn9 gn9Var) {
        a(gn9Var);
    }

    @Override
    public final gn9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(b65 b65Var) {
        switch (this.q) {
            case 0:
                vjd vjdVar = (vjd) b65Var;
                fkd fkdVar = (fkd) vjdVar.k();
                yjd yjdVar = new yjd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = vjdVar.F;
                Parcel e = fkdVar.e();
                int i = sjd.a;
                e.writeStrongBinder(yjdVar);
                sjd.c(e, googleSignInOptions);
                fkdVar.f(e, 102);
                return;
            default:
                vjd vjdVar2 = (vjd) b65Var;
                fkd fkdVar2 = (fkd) vjdVar2.k();
                yjd yjdVar2 = new yjd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = vjdVar2.F;
                Parcel e2 = fkdVar2.e();
                int i2 = sjd.a;
                e2.writeStrongBinder(yjdVar2);
                sjd.c(e2, googleSignInOptions2);
                fkdVar2.f(e2, 103);
                return;
        }
    }
}
