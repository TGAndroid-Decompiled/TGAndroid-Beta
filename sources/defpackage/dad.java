package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class dad {
    public final byte a;
    public final ds2 b;

    public dad(ds2 ds2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(ds2Var);
                this.b = ds2Var;
                return;
            default:
                Objects.requireNonNull(ds2Var);
                this.b = ds2Var;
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
        ds2 ds2Var = this.b;
        switch (b) {
            case 0:
                gq9 gq9Var = (gq9) ds2Var.a;
                su suVar = (su) gq9Var.b;
                k4f k4fVar = (k4f) gq9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = k4fVar.R();
                    sod.b(R, bundle);
                    k4fVar.V(R, 2);
                    opd.b(bundle, null);
                    Parcel Q = k4fVar.Q(k4fVar.R(), 8);
                    um5 T = gt7.T(Q.readStrongBinder());
                    Q.recycle();
                    gq9Var.d = (View) gt7.U(T);
                    suVar.removeAllViews();
                    suVar.addView((View) gq9Var.d);
                    return;
                } catch (RemoteException e) {
                    w3d.k(e);
                    return;
                }
            default:
                gq9 gq9Var2 = (gq9) ds2Var.a;
                gq9Var2.getClass();
                try {
                    k4f k4fVar2 = (k4f) gq9Var2.c;
                    k4fVar2.V(k4fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    w3d.k(e2);
                    return;
                }
        }
    }
}
