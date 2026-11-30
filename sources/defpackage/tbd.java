package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class tbd extends jg0 {
    public final byte q;

    public tbd(l9d l9dVar, byte b) {
        super(p40.a, l9dVar);
        this.q = b;
    }

    @Override
    public final void a(sg9 sg9Var) {
        a(sg9Var);
    }

    @Override
    public final sg9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(a15 a15Var) {
        switch (this.q) {
            case 0:
                nbd nbdVar = (nbd) a15Var;
                xbd xbdVar = (xbd) nbdVar.k();
                qbd qbdVar = new qbd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = nbdVar.F;
                Parcel e = xbdVar.e();
                int i = kbd.a;
                e.writeStrongBinder(qbdVar);
                kbd.c(e, googleSignInOptions);
                xbdVar.f(e, 102);
                return;
            default:
                nbd nbdVar2 = (nbd) a15Var;
                xbd xbdVar2 = (xbd) nbdVar2.k();
                qbd qbdVar2 = new qbd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = nbdVar2.F;
                Parcel e2 = xbdVar2.e();
                int i2 = kbd.a;
                e2.writeStrongBinder(qbdVar2);
                kbd.c(e2, googleSignInOptions2);
                xbdVar2.f(e2, 103);
                return;
        }
    }
}
