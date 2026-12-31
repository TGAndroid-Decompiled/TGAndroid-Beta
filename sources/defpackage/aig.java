package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class aig extends di0 {
    public final byte q;

    public aig(rfg rfgVar, byte b) {
        super(n60.a, rfgVar);
        this.q = b;
    }

    @Override
    public final void a(qi9 qi9Var) {
        a(qi9Var);
    }

    @Override
    public final qi9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(w45 w45Var) {
        switch (this.q) {
            case 0:
                uhg uhgVar = (uhg) w45Var;
                eig eigVar = (eig) uhgVar.k();
                xhg xhgVar = new xhg(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = uhgVar.F;
                Parcel e = eigVar.e();
                int i = rhg.a;
                e.writeStrongBinder(xhgVar);
                rhg.c(e, googleSignInOptions);
                eigVar.f(e, 102);
                return;
            default:
                uhg uhgVar2 = (uhg) w45Var;
                eig eigVar2 = (eig) uhgVar2.k();
                xhg xhgVar2 = new xhg(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = uhgVar2.F;
                Parcel e2 = eigVar2.e();
                int i2 = rhg.a;
                e2.writeStrongBinder(xhgVar2);
                rhg.c(e2, googleSignInOptions2);
                eigVar2.f(e2, 103);
                return;
        }
    }
}
