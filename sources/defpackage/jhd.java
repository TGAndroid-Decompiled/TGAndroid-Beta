package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class jhd extends mh0 {
    public final byte q;

    public jhd(afd afdVar, byte b) {
        super(s50.a, afdVar);
        this.q = b;
    }

    @Override
    public final void a(kl9 kl9Var) {
        a(kl9Var);
    }

    @Override
    public final kl9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(c45 c45Var) {
        switch (this.q) {
            case 0:
                dhd dhdVar = (dhd) c45Var;
                nhd nhdVar = (nhd) dhdVar.k();
                ghd ghdVar = new ghd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = dhdVar.F;
                Parcel e = nhdVar.e();
                int i = ahd.a;
                e.writeStrongBinder(ghdVar);
                ahd.c(e, googleSignInOptions);
                nhdVar.f(e, 102);
                return;
            default:
                dhd dhdVar2 = (dhd) c45Var;
                nhd nhdVar2 = (nhd) dhdVar2.k();
                ghd ghdVar2 = new ghd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = dhdVar2.F;
                Parcel e2 = nhdVar2.e();
                int i2 = ahd.a;
                e2.writeStrongBinder(ghdVar2);
                ahd.c(e2, googleSignInOptions2);
                nhdVar2.f(e2, 103);
                return;
        }
    }
}
