package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class ncd {
    public final byte a;
    public final v2c b;

    public ncd(v2c v2cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(v2cVar);
                this.b = v2cVar;
                return;
            default:
                Objects.requireNonNull(v2cVar);
                this.b = v2cVar;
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
        v2c v2cVar = this.b;
        switch (b) {
            case 0:
                is9 is9Var = (is9) v2cVar.b;
                rt rtVar = (rt) is9Var.b;
                t6f t6fVar = (t6f) is9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = t6fVar.R();
                    crd.b(R, bundle);
                    t6fVar.V(R, 2);
                    yrd.b(bundle, null);
                    Parcel Q = t6fVar.Q(t6fVar.R(), 8);
                    ao5 T = jv7.T(Q.readStrongBinder());
                    Q.recycle();
                    is9Var.d = (View) jv7.U(T);
                    rtVar.removeAllViews();
                    rtVar.addView((View) is9Var.d);
                    return;
                } catch (RemoteException e) {
                    u5d.k(e);
                    return;
                }
            default:
                is9 is9Var2 = (is9) v2cVar.b;
                is9Var2.getClass();
                try {
                    t6f t6fVar2 = (t6f) is9Var2.c;
                    t6fVar2.V(t6fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    u5d.k(e2);
                    return;
                }
        }
    }
}
