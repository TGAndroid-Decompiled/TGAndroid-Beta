package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class pud extends fi0 {
    public final byte q;

    public pud(esd esdVar, byte b) {
        super(j60.a, esdVar);
        this.q = b;
    }

    @Override
    public final void a(eu9 eu9Var) {
        a(eu9Var);
    }

    @Override
    public final eu9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(oa5 oa5Var) {
        switch (this.q) {
            case 0:
                jud judVar = (jud) oa5Var;
                tud tudVar = (tud) judVar.k();
                mud mudVar = new mud(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = judVar.F;
                Parcel e = tudVar.e();
                int i = gud.a;
                e.writeStrongBinder(mudVar);
                gud.c(e, googleSignInOptions);
                tudVar.f(e, 102);
                return;
            default:
                jud judVar2 = (jud) oa5Var;
                tud tudVar2 = (tud) judVar2.k();
                mud mudVar2 = new mud(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = judVar2.F;
                Parcel e2 = tudVar2.e();
                int i2 = gud.a;
                e2.writeStrongBinder(mudVar2);
                gud.c(e2, googleSignInOptions2);
                tudVar2.f(e2, 103);
                return;
        }
    }
}
