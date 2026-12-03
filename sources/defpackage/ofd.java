package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class ofd extends ih0 {
    public final byte q;

    public ofd(fdd fddVar, byte b) {
        super(n50.a, fddVar);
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
    public final void n(o35 o35Var) {
        switch (this.q) {
            case 0:
                ifd ifdVar = (ifd) o35Var;
                sfd sfdVar = (sfd) ifdVar.k();
                lfd lfdVar = new lfd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ifdVar.F;
                Parcel e = sfdVar.e();
                int i = ffd.a;
                e.writeStrongBinder(lfdVar);
                ffd.c(e, googleSignInOptions);
                sfdVar.f(e, 102);
                return;
            default:
                ifd ifdVar2 = (ifd) o35Var;
                sfd sfdVar2 = (sfd) ifdVar2.k();
                lfd lfdVar2 = new lfd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ifdVar2.F;
                Parcel e2 = sfdVar2.e();
                int i2 = ffd.a;
                e2.writeStrongBinder(lfdVar2);
                ffd.c(e2, googleSignInOptions2);
                sfdVar2.f(e2, 103);
                return;
        }
    }
}
