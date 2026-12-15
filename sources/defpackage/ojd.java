package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class ojd extends th0 {
    public final byte q;

    public ojd(ehd ehdVar, byte b) {
        super(y50.a, ehdVar);
        this.q = b;
    }

    @Override
    public final void a(an9 an9Var) {
        a(an9Var);
    }

    @Override
    public final an9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(w55 w55Var) {
        switch (this.q) {
            case 0:
                ijd ijdVar = (ijd) w55Var;
                sjd sjdVar = (sjd) ijdVar.k();
                ljd ljdVar = new ljd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ijdVar.F;
                Parcel e = sjdVar.e();
                int i = fjd.a;
                e.writeStrongBinder(ljdVar);
                fjd.c(e, googleSignInOptions);
                sjdVar.f(e, 102);
                return;
            default:
                ijd ijdVar2 = (ijd) w55Var;
                sjd sjdVar2 = (sjd) ijdVar2.k();
                ljd ljdVar2 = new ljd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ijdVar2.F;
                Parcel e2 = sjdVar2.e();
                int i2 = fjd.a;
                e2.writeStrongBinder(ljdVar2);
                fjd.c(e2, googleSignInOptions2);
                sjdVar2.f(e2, 103);
                return;
        }
    }
}
