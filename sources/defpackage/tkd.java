package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class tkd {
    public final af1 a;

    public tkd(af1 af1Var) {
        this.a = af1Var;
    }

    public final void a() {
        af1 af1Var = this.a;
        pnd pndVar = af1Var.e;
        if (pndVar != null) {
            try {
                ri9 ri9Var = af1Var.j;
                if (ri9Var != null) {
                    ri9Var.u();
                }
                end endVar = (end) pndVar;
                Parcel R = endVar.R();
                int i = qvd.a;
                R.writeInt(0);
                endVar.V(R, 1);
            } catch (RemoteException e) {
                af1.m.a(e, "Unable to call %s on %s.", "onConnected", pnd.class.getSimpleName());
            }
            rid ridVar = af1Var.l;
            if (ridVar != null) {
                mo2.L((mo2) ridVar.b, new dxf(new gn8(3)));
            }
        }
    }
}
