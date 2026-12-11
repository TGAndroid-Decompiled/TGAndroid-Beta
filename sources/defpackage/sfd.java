package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class sfd {
    public final byte a;
    public final x5c b;

    public sfd(x5c x5cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(x5cVar);
                this.b = x5cVar;
                return;
            default:
                Objects.requireNonNull(x5cVar);
                this.b = x5cVar;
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
        x5c x5cVar = this.b;
        switch (b) {
            case 0:
                op9 op9Var = (op9) x5cVar.b;
                f6a f6aVar = (f6a) op9Var.b;
                x9f x9fVar = (x9f) op9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = x9fVar.R();
                    iud.b(R, bundle);
                    x9fVar.V(R, 2);
                    evd.b(bundle, null);
                    Parcel Q = x9fVar.Q(x9fVar.R(), 8);
                    mq5 T = hy7.T(Q.readStrongBinder());
                    Q.recycle();
                    op9Var.d = (View) hy7.U(T);
                    f6aVar.removeAllViews();
                    f6aVar.addView((View) op9Var.d);
                    return;
                } catch (RemoteException e) {
                    t8d.j(e);
                    return;
                }
            default:
                op9 op9Var2 = (op9) x5cVar.b;
                op9Var2.getClass();
                try {
                    x9f x9fVar2 = (x9f) op9Var2.c;
                    x9fVar2.V(x9fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    t8d.j(e2);
                    return;
                }
        }
    }
}
