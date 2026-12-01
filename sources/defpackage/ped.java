package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class ped extends ug0 {
    public final byte q;

    public ped(hcd hcdVar, byte b) {
        super(z40.a, hcdVar);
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
    public final void n(s25 s25Var) {
        switch (this.q) {
            case 0:
                jed jedVar = (jed) s25Var;
                ted tedVar = (ted) jedVar.k();
                med medVar = new med(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = jedVar.F;
                Parcel e = tedVar.e();
                int i = ged.a;
                e.writeStrongBinder(medVar);
                ged.c(e, googleSignInOptions);
                tedVar.f(e, 102);
                return;
            default:
                jed jedVar2 = (jed) s25Var;
                ted tedVar2 = (ted) jedVar2.k();
                med medVar2 = new med(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = jedVar2.F;
                Parcel e2 = tedVar2.e();
                int i2 = ged.a;
                e2.writeStrongBinder(medVar2);
                ged.c(e2, googleSignInOptions2);
                tedVar2.f(e2, 103);
                return;
        }
    }
}
