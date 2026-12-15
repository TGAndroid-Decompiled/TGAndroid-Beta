package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class khd {
    public final byte a;
    public final q7c b;

    public khd(q7c q7cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(q7cVar);
                this.b = q7cVar;
                return;
            default:
                Objects.requireNonNull(q7cVar);
                this.b = q7cVar;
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
        q7c q7cVar = this.b;
        switch (b) {
            case 0:
                ym9 ym9Var = (ym9) q7cVar.b;
                j7a j7aVar = (j7a) ym9Var.b;
                qbf qbfVar = (qbf) ym9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = qbfVar.R();
                    zvd.b(R, bundle);
                    qbfVar.V(R, 2);
                    vwd.b(bundle, null);
                    Parcel Q = qbfVar.Q(qbfVar.R(), 8);
                    hr5 T = ez7.T(Q.readStrongBinder());
                    Q.recycle();
                    ym9Var.d = (View) ez7.U(T);
                    j7aVar.removeAllViews();
                    j7aVar.addView((View) ym9Var.d);
                    return;
                } catch (RemoteException e) {
                    oad.g(e);
                    return;
                }
            default:
                ym9 ym9Var2 = (ym9) q7cVar.b;
                ym9Var2.getClass();
                try {
                    qbf qbfVar2 = (qbf) ym9Var2.c;
                    qbfVar2.V(qbfVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    oad.g(e2);
                    return;
                }
        }
    }
}
