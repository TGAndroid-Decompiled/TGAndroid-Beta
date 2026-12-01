package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class jcd {
    public final byte a;
    public final q2c b;

    public jcd(q2c q2cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(q2cVar);
                this.b = q2cVar;
                return;
            default:
                Objects.requireNonNull(q2cVar);
                this.b = q2cVar;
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
        q2c q2cVar = this.b;
        switch (b) {
            case 0:
                ds9 ds9Var = (ds9) q2cVar.b;
                rt rtVar = (rt) ds9Var.b;
                p6f p6fVar = (p6f) ds9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = p6fVar.R();
                    yqd.b(R, bundle);
                    p6fVar.V(R, 2);
                    urd.b(bundle, null);
                    Parcel Q = p6fVar.Q(p6fVar.R(), 8);
                    ao5 T = fv7.T(Q.readStrongBinder());
                    Q.recycle();
                    ds9Var.d = (View) fv7.U(T);
                    rtVar.removeAllViews();
                    rtVar.addView((View) ds9Var.d);
                    return;
                } catch (RemoteException e) {
                    p5d.k(e);
                    return;
                }
            default:
                ds9 ds9Var2 = (ds9) q2cVar.b;
                ds9Var2.getClass();
                try {
                    p6f p6fVar2 = (p6f) ds9Var2.c;
                    p6fVar2.V(p6fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    p5d.k(e2);
                    return;
                }
        }
    }
}
