package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class ksd {
    public final byte a;
    public final igc b;

    public ksd(igc igcVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(igcVar);
                this.b = igcVar;
                return;
            default:
                Objects.requireNonNull(igcVar);
                this.b = igcVar;
                return;
        }
    }

    public final int a() {
        switch (this.a) {
            case 0:
                return 1;
            default:
                return 5;
        }
    }

    public final void b() {
        byte b = this.a;
        igc igcVar = this.b;
        switch (b) {
            case 0:
                e29 e29Var = (e29) igcVar.b;
                gfa gfaVar = (gfa) e29Var.b;
                kmf kmfVar = (kmf) e29Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = kmfVar.R();
                    u6e.b(R, bundle);
                    kmfVar.V(R, 2);
                    q7e.b(bundle, null);
                    Parcel Q = kmfVar.Q(kmfVar.R(), 8);
                    ew5 T = l58.T(Q.readStrongBinder());
                    Q.recycle();
                    e29Var.d = (View) l58.U(T);
                    gfaVar.removeAllViews();
                    gfaVar.addView((View) e29Var.d);
                    return;
                } catch (RemoteException e) {
                    hpd.i(e);
                    return;
                }
            default:
                e29 e29Var2 = (e29) igcVar.b;
                e29Var2.getClass();
                try {
                    kmf kmfVar2 = (kmf) e29Var2.c;
                    kmfVar2.V(kmfVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    hpd.i(e2);
                    return;
                }
        }
    }
}
