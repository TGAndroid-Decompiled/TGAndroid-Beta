package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class led extends ug0 {
    public final byte q;

    public led(dcd dcdVar, byte b) {
        super(z40.a, dcdVar);
        this.q = b;
    }

    @Override
    public final void a(aj9 aj9Var) {
        a(aj9Var);
    }

    @Override
    public final aj9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(s25 s25Var) {
        switch (this.q) {
            case 0:
                fed fedVar = (fed) s25Var;
                ped pedVar = (ped) fedVar.k();
                ied iedVar = new ied(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = fedVar.F;
                Parcel e = pedVar.e();
                int i = ced.a;
                e.writeStrongBinder(iedVar);
                ced.c(e, googleSignInOptions);
                pedVar.f(e, 102);
                return;
            default:
                fed fedVar2 = (fed) s25Var;
                ped pedVar2 = (ped) fedVar2.k();
                ied iedVar2 = new ied(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = fedVar2.F;
                Parcel e2 = pedVar2.e();
                int i2 = ced.a;
                e2.writeStrongBinder(iedVar2);
                ced.c(e2, googleSignInOptions2);
                pedVar2.f(e2, 103);
                return;
        }
    }
}
