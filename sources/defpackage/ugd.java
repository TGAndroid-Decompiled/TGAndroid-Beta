package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ugd {
    public final me1 a;

    public ugd(me1 me1Var) {
        this.a = me1Var;
    }

    public final void a() {
        me1 me1Var = this.a;
        qjd qjdVar = me1Var.e;
        if (qjdVar != null) {
            try {
                ff9 ff9Var = me1Var.j;
                if (ff9Var != null) {
                    ff9Var.u();
                }
                fjd fjdVar = (fjd) qjdVar;
                Parcel R = fjdVar.R();
                int i = trd.a;
                R.writeInt(0);
                fjdVar.V(R, 1);
            } catch (RemoteException e) {
                me1.m.a(e, "Unable to call %s on %s.", "onConnected", qjd.class.getSimpleName());
            }
            nhe nheVar = me1Var.l;
            if (nheVar != null) {
                rn2.L((rn2) nheVar.b, new ftf(new vj8(3)));
            }
        }
    }
}
