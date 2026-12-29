package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class lag extends ji0 {
    public final byte q;

    public lag(b8g b8gVar, byte b) {
        super(s60.a, b8gVar);
        this.q = b;
    }

    @Override
    public final void a(do9 do9Var) {
        a(do9Var);
    }

    @Override
    public final do9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(q75 q75Var) {
        switch (this.q) {
            case 0:
                fag fagVar = (fag) q75Var;
                pag pagVar = (pag) fagVar.k();
                iag iagVar = new iag(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = fagVar.F;
                Parcel e = pagVar.e();
                int i = cag.a;
                e.writeStrongBinder(iagVar);
                cag.c(e, googleSignInOptions);
                pagVar.f(e, 102);
                return;
            default:
                fag fagVar2 = (fag) q75Var;
                pag pagVar2 = (pag) fagVar2.k();
                iag iagVar2 = new iag(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = fagVar2.F;
                Parcel e2 = pagVar2.e();
                int i2 = cag.a;
                e2.writeStrongBinder(iagVar2);
                cag.c(e2, googleSignInOptions2);
                pagVar2.f(e2, 103);
                return;
        }
    }
}
