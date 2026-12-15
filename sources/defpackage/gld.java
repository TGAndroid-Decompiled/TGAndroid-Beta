package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class gld {
    public final af1 a;

    public gld(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        af1 af1Var = this.a;
        cod codVar = af1Var.e;
        if (codVar != null) {
            try {
                xi9 xi9Var = af1Var.j;
                if (xi9Var != null) {
                    xi9Var.u();
                }
                rnd rndVar = (rnd) codVar;
                Parcel R = rndVar.R();
                int i = ewd.a;
                R.writeInt(0);
                rndVar.V(R, 1);
            } catch (RemoteException e) {
                af1.m.a(e, "Unable to call %s on %s.", "onConnected", cod.class.getSimpleName());
            }
            ejd ejdVar = af1Var.l;
            if (ejdVar != null) {
                mo2.L((mo2) ejdVar.b, new rxf(new mn8(3)));
            }
        }
    }
}
