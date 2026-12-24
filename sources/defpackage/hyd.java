package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class hyd {
    public final rg1 a;

    public hyd(rg1 rg1Var) {
        this.a = rg1Var;
    }

    public final void a() {
        rg1 rg1Var = this.a;
        a1e a1eVar = rg1Var.e;
        if (a1eVar != null) {
            try {
                lr9 lr9Var = rg1Var.j;
                if (lr9Var != null) {
                    lr9Var.u();
                }
                p0e p0eVar = (p0e) a1eVar;
                Parcel R = p0eVar.R();
                int i = a9e.a;
                R.writeInt(0);
                p0eVar.V(R, 1);
            } catch (RemoteException e) {
                rg1.m.a(e, "Unable to call %s on %s.", "onConnected", a1e.class.getSimpleName());
            }
            jxd jxdVar = rg1Var.l;
            if (jxdVar != null) {
                rq2.L((rq2) jxdVar.b, new jag(new ov8(3)));
            }
        }
    }
}
