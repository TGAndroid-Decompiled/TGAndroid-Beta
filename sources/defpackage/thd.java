package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class thd {
    public final byte a;
    public final x7c b;

    public thd(x7c x7cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(x7cVar);
                this.b = x7cVar;
                return;
            default:
                Objects.requireNonNull(x7cVar);
                this.b = x7cVar;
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
        x7c x7cVar = this.b;
        switch (b) {
            case 0:
                bn9 bn9Var = (bn9) x7cVar.b;
                m7a m7aVar = (m7a) bn9Var.b;
                acf acfVar = (acf) bn9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = acfVar.R();
                    jwd.b(R, bundle);
                    acfVar.V(R, 2);
                    fxd.b(bundle, null);
                    Parcel Q = acfVar.Q(acfVar.R(), 8);
                    jr5 T = hz7.T(Q.readStrongBinder());
                    Q.recycle();
                    bn9Var.d = (View) hz7.U(T);
                    m7aVar.removeAllViews();
                    m7aVar.addView((View) bn9Var.d);
                    return;
                } catch (RemoteException e) {
                    xad.g(e);
                    return;
                }
            default:
                bn9 bn9Var2 = (bn9) x7cVar.b;
                bn9Var2.getClass();
                try {
                    acf acfVar2 = (acf) bn9Var2.c;
                    acfVar2.V(acfVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    xad.g(e2);
                    return;
                }
        }
    }
}
