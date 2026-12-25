package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class tvd extends fj0 {
    public final byte q;

    public tvd(itd itdVar, byte b) {
        super(j70.a, itdVar);
        this.q = b;
    }

    @Override
    public final void a(vu9 vu9Var) {
        a(vu9Var);
    }

    @Override
    public final vu9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(vb5 vb5Var) {
        switch (this.q) {
            case 0:
                nvd nvdVar = (nvd) vb5Var;
                xvd xvdVar = (xvd) nvdVar.k();
                qvd qvdVar = new qvd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = nvdVar.F;
                Parcel e = xvdVar.e();
                int i = kvd.a;
                e.writeStrongBinder(qvdVar);
                kvd.c(e, googleSignInOptions);
                xvdVar.f(e, 102);
                return;
            default:
                nvd nvdVar2 = (nvd) vb5Var;
                xvd xvdVar2 = (xvd) nvdVar2.k();
                qvd qvdVar2 = new qvd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = nvdVar2.F;
                Parcel e2 = xvdVar2.e();
                int i2 = kvd.a;
                e2.writeStrongBinder(qvdVar2);
                kvd.c(e2, googleSignInOptions2);
                xvdVar2.f(e2, 103);
                return;
        }
    }
}
