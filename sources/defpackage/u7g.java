package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class u7g {
    public final cf1 a;

    public u7g(cf1 cf1Var) {
        this.a = cf1Var;
    }

    public final void a() {
        cf1 cf1Var = this.a;
        oag oagVar = cf1Var.e;
        if (oagVar != null) {
            try {
                ai9 ai9Var = cf1Var.j;
                if (ai9Var != null) {
                    ai9Var.u();
                }
                dag dagVar = (dag) oagVar;
                Parcel R = dagVar.R();
                int i = pig.a;
                R.writeInt(0);
                dagVar.V(R, 1);
            } catch (RemoteException e) {
                cf1.m.a(e, "Unable to call %s on %s.", "onConnected", oag.class.getSimpleName());
            }
            x6b x6bVar = cf1Var.l;
            if (x6bVar != null) {
                un2.O((un2) x6bVar.b, new xji(new an8(3)));
            }
        }
    }
}
