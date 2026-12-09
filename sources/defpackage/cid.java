package defpackage;

import android.os.Parcel;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.Status;
public final class cid extends sh0 {
    public final byte q;

    public cid(tfd tfdVar, byte b) {
        super(x50.a, tfdVar);
        this.q = b;
    }

    @Override
    public final void a(em9 em9Var) {
        a(em9Var);
    }

    @Override
    public final em9 d(Status status) {
        byte b = this.q;
        return status;
    }

    @Override
    public final void n(h55 h55Var) {
        switch (this.q) {
            case 0:
                whd whdVar = (whd) h55Var;
                gid gidVar = (gid) whdVar.k();
                zhd zhdVar = new zhd(this, (byte) 0);
                GoogleSignInOptions googleSignInOptions = whdVar.F;
                Parcel e = gidVar.e();
                int i = thd.a;
                e.writeStrongBinder(zhdVar);
                thd.c(e, googleSignInOptions);
                gidVar.f(e, 102);
                return;
            default:
                whd whdVar2 = (whd) h55Var;
                gid gidVar2 = (gid) whdVar2.k();
                zhd zhdVar2 = new zhd(this, (byte) 1);
                GoogleSignInOptions googleSignInOptions2 = whdVar2.F;
                Parcel e2 = gidVar2.e();
                int i2 = thd.a;
                e2.writeStrongBinder(zhdVar2);
                thd.c(e2, googleSignInOptions2);
                gidVar2.f(e2, 103);
                return;
        }
    }
}
