package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class ldd {
    public final ne1 a;

    public ldd(ne1 ne1Var) {
        this.a = ne1Var;
    }

    public final void a() {
        ne1 ne1Var = this.a;
        hgd hgdVar = ne1Var.e;
        if (hgdVar != null) {
            try {
                nc9 nc9Var = ne1Var.j;
                if (nc9Var != null) {
                    nc9Var.u();
                }
                wfd wfdVar = (wfd) hgdVar;
                Parcel R = wfdVar.R();
                int i = jod.a;
                R.writeInt(0);
                wfdVar.V(R, 1);
            } catch (RemoteException e) {
                ne1.m.a(e, "Unable to call %s on %s.", "onConnected", hgd.class.getSimpleName());
            }
            u6e u6eVar = ne1Var.l;
            if (u6eVar != null) {
                hn2.K((hn2) u6eVar.b, new wpf(new ah8(3)));
            }
        }
    }
}
