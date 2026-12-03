package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class tgd {
    public final me1 a;

    public tgd(me1 me1Var) {
        this.a = me1Var;
    }

    public final void a() {
        me1 me1Var = this.a;
        pjd pjdVar = me1Var.e;
        if (pjdVar != null) {
            try {
                ef9 ef9Var = me1Var.j;
                if (ef9Var != null) {
                    ef9Var.u();
                }
                ejd ejdVar = (ejd) pjdVar;
                Parcel R = ejdVar.R();
                int i = srd.a;
                R.writeInt(0);
                ejdVar.V(R, 1);
            } catch (RemoteException e) {
                me1.m.a(e, "Unable to call %s on %s.", "onConnected", pjd.class.getSimpleName());
            }
            mhe mheVar = me1Var.l;
            if (mheVar != null) {
                rn2.L((rn2) mheVar.b, new etf(new uj8(3)));
            }
        }
    }
}
