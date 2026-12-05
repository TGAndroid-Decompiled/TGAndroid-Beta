package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class afd {
    public final byte a;
    public final c5c b;

    public afd(c5c c5cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(c5cVar);
                this.b = c5cVar;
                return;
            default:
                Objects.requireNonNull(c5cVar);
                this.b = c5cVar;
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
        c5c c5cVar = this.b;
        switch (b) {
            case 0:
                du9 du9Var = (du9) c5cVar.b;
                fu fuVar = (fu) du9Var.b;
                h9f h9fVar = (h9f) du9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = h9fVar.R();
                    rtd.b(R, bundle);
                    h9fVar.V(R, 2);
                    nud.b(bundle, null);
                    Parcel Q = h9fVar.Q(h9fVar.R(), 8);
                    dp5 T = ix7.T(Q.readStrongBinder());
                    Q.recycle();
                    du9Var.d = (View) ix7.U(T);
                    fuVar.removeAllViews();
                    fuVar.addView((View) du9Var.d);
                    return;
                } catch (RemoteException e) {
                    b8d.j(e);
                    return;
                }
            default:
                du9 du9Var2 = (du9) c5cVar.b;
                du9Var2.getClass();
                try {
                    h9f h9fVar2 = (h9f) du9Var2.c;
                    h9fVar2.V(h9fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    b8d.j(e2);
                    return;
                }
        }
    }
}
