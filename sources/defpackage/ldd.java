package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class ldd {
    public final byte a;
    public final o3c b;

    public ldd(o3c o3cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(o3cVar);
                this.b = o3cVar;
                return;
            default:
                Objects.requireNonNull(o3cVar);
                this.b = o3cVar;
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
        o3c o3cVar = this.b;
        switch (b) {
            case 0:
                ys9 ys9Var = (ys9) o3cVar.b;
                fu fuVar = (fu) ys9Var.b;
                r7f r7fVar = (r7f) ys9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = r7fVar.R();
                    bsd.b(R, bundle);
                    r7fVar.V(R, 2);
                    xsd.b(bundle, null);
                    Parcel Q = r7fVar.Q(r7fVar.R(), 8);
                    wo5 T = zv7.T(Q.readStrongBinder());
                    Q.recycle();
                    ys9Var.d = (View) zv7.U(T);
                    fuVar.removeAllViews();
                    fuVar.addView((View) ys9Var.d);
                    return;
                } catch (RemoteException e) {
                    h7d.k(e);
                    return;
                }
            default:
                ys9 ys9Var2 = (ys9) o3cVar.b;
                ys9Var2.getClass();
                try {
                    r7f r7fVar2 = (r7f) ys9Var2.c;
                    r7fVar2.V(r7fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    h7d.k(e2);
                    return;
                }
        }
    }
}
