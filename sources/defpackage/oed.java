package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class oed extends ug0 {
    public final byte q;

    public oed(gcd gcdVar, byte b) {
        super(z40.a, gcdVar);
        this.q = b;
    }

    @Override
    public final void a(dj9 dj9Var) {
        a(dj9Var);
    }

    @Override
    public final dj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(t25 t25Var) {
        switch (this.q) {
            case 0:
                ied iedVar = (ied) t25Var;
                sed sedVar = (sed) iedVar.k();
                led ledVar = new led(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = iedVar.F;
                Parcel e = sedVar.e();
                int i = fed.a;
                e.writeStrongBinder(ledVar);
                fed.c(e, googleSignInOptions);
                sedVar.f(e, 102);
                return;
            default:
                ied iedVar2 = (ied) t25Var;
                sed sedVar2 = (sed) iedVar2.k();
                led ledVar2 = new led(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = iedVar2.F;
                Parcel e2 = sedVar2.e();
                int i2 = fed.a;
                e2.writeStrongBinder(ledVar2);
                fed.c(e2, googleSignInOptions2);
                sedVar2.f(e2, 103);
                return;
        }
    }
}
