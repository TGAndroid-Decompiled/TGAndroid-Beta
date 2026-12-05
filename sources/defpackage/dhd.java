package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class dhd extends ih0 {
    public final byte q;

    public dhd(ued uedVar, byte b) {
        super(n50.a, uedVar);
        this.q = b;
    }

    @Override
    public final void a(zk9 zk9Var) {
        a(zk9Var);
    }

    @Override
    public final zk9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(w35 w35Var) {
        switch (this.q) {
            case 0:
                xgd xgdVar = (xgd) w35Var;
                hhd hhdVar = (hhd) xgdVar.k();
                ahd ahdVar = new ahd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = xgdVar.F;
                Parcel e = hhdVar.e();
                int i = ugd.a;
                e.writeStrongBinder(ahdVar);
                ugd.c(e, googleSignInOptions);
                hhdVar.f(e, 102);
                return;
            default:
                xgd xgdVar2 = (xgd) w35Var;
                hhd hhdVar2 = (hhd) xgdVar2.k();
                ahd ahdVar2 = new ahd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = xgdVar2.F;
                Parcel e2 = hhdVar2.e();
                int i2 = ugd.a;
                e2.writeStrongBinder(ahdVar2);
                ugd.c(e2, googleSignInOptions2);
                hhdVar2.f(e2, 103);
                return;
        }
    }
}
