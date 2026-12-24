package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class cxd extends fj0 {
    public final byte q;

    public cxd(rud rudVar, byte b) {
        super(j70.a, rudVar);
        this.q = b;
    }

    @Override
    public final void a(vv9 vv9Var) {
        a(vv9Var);
    }

    @Override
    public final vv9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(yb5 yb5Var) {
        switch (this.q) {
            case 0:
                wwd wwdVar = (wwd) yb5Var;
                gxd gxdVar = (gxd) wwdVar.k();
                zwd zwdVar = new zwd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = wwdVar.F;
                Parcel e = gxdVar.e();
                int i = twd.a;
                e.writeStrongBinder(zwdVar);
                twd.c(e, googleSignInOptions);
                gxdVar.f(e, 102);
                return;
            default:
                wwd wwdVar2 = (wwd) yb5Var;
                gxd gxdVar2 = (gxd) wwdVar2.k();
                zwd zwdVar2 = new zwd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = wwdVar2.F;
                Parcel e2 = gxdVar2.e();
                int i2 = twd.a;
                e2.writeStrongBinder(zwdVar2);
                twd.c(e2, googleSignInOptions2);
                gxdVar2.f(e2, 103);
                return;
        }
    }
}
