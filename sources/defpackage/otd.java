package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class otd {
    public final byte a;
    public final ov2 b;

    public otd(ov2 ov2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(ov2Var);
                this.b = ov2Var;
                return;
            default:
                Objects.requireNonNull(ov2Var);
                this.b = ov2Var;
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
        ov2 ov2Var = this.b;
        switch (b) {
            case 0:
                xg8 xg8Var = (xg8) ov2Var.a;
                xfa xfaVar = (xfa) xg8Var.b;
                onf onfVar = (onf) xg8Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = onfVar.R();
                    a8e.b(R, bundle);
                    onfVar.V(R, 2);
                    w8e.b(bundle, null);
                    Parcel Q = onfVar.Q(onfVar.R(), 8);
                    hx5 T = m68.T(Q.readStrongBinder());
                    Q.recycle();
                    xg8Var.d = (View) m68.U(T);
                    xfaVar.removeAllViews();
                    xfaVar.addView((View) xg8Var.d);
                    return;
                } catch (RemoteException e) {
                    pod.k(e);
                    return;
                }
            default:
                xg8 xg8Var2 = (xg8) ov2Var.a;
                xg8Var2.getClass();
                try {
                    onf onfVar2 = (onf) xg8Var2.c;
                    onfVar2.V(onfVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    pod.k(e2);
                    return;
                }
        }
    }
}
