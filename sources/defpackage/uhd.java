package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class uhd extends th0 {
    public final byte q;

    public uhd(mfd mfdVar, byte b) {
        super(x50.a, mfdVar);
        this.q = b;
    }

    @Override
    public final void a(wl9 wl9Var) {
        a(wl9Var);
    }

    @Override
    public final wl9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(h55 h55Var) {
        switch (this.q) {
            case 0:
                ohd ohdVar = (ohd) h55Var;
                yhd yhdVar = (yhd) ohdVar.k();
                rhd rhdVar = new rhd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = ohdVar.F;
                Parcel e = yhdVar.e();
                int i = lhd.a;
                e.writeStrongBinder(rhdVar);
                lhd.c(e, googleSignInOptions);
                yhdVar.f(e, 102);
                return;
            default:
                ohd ohdVar2 = (ohd) h55Var;
                yhd yhdVar2 = (yhd) ohdVar2.k();
                rhd rhdVar2 = new rhd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = ohdVar2.F;
                Parcel e2 = yhdVar2.e();
                int i2 = lhd.a;
                e2.writeStrongBinder(rhdVar2);
                lhd.c(e2, googleSignInOptions2);
                yhdVar2.f(e2, 103);
                return;
        }
    }
}
