package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class gcd extends kh0 {
    public final byte q;

    public gcd(x9d x9dVar, byte b) {
        super(p50.a, x9dVar);
        this.q = b;
    }

    @Override
    public final void a(ch9 ch9Var) {
        a(ch9Var);
    }

    @Override
    public final ch9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(w15 w15Var) {
        switch (this.q) {
            case 0:
                acd acdVar = (acd) w15Var;
                kcd kcdVar = (kcd) acdVar.k();
                dcd dcdVar = new dcd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = acdVar.F;
                Parcel e = kcdVar.e();
                int i = xbd.a;
                e.writeStrongBinder(dcdVar);
                xbd.c(e, googleSignInOptions);
                kcdVar.f(e, 102);
                return;
            default:
                acd acdVar2 = (acd) w15Var;
                kcd kcdVar2 = (kcd) acdVar2.k();
                dcd dcdVar2 = new dcd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = acdVar2.F;
                Parcel e2 = kcdVar2.e();
                int i2 = xbd.a;
                e2.writeStrongBinder(dcdVar2);
                xbd.c(e2, googleSignInOptions2);
                kcdVar2.f(e2, 103);
                return;
        }
    }
}
