package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class hld {
    public final byte a;
    public final gt2 b;

    public hld(gt2 gt2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(gt2Var);
                this.b = gt2Var;
                return;
            default:
                Objects.requireNonNull(gt2Var);
                this.b = gt2Var;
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
        gt2 gt2Var = this.b;
        switch (b) {
            case 0:
                on9 on9Var = (on9) gt2Var.a;
                k9a k9aVar = (k9a) on9Var.b;
                nff nffVar = (nff) on9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = nffVar.R();
                    xzd.b(R, bundle);
                    nffVar.V(R, 2);
                    u0e.b(bundle, null);
                    Parcel Q = nffVar.Q(nffVar.R(), 8);
                    xr5 T = o08.T(Q.readStrongBinder());
                    Q.recycle();
                    on9Var.d = (View) o08.U(T);
                    k9aVar.removeAllViews();
                    k9aVar.addView((View) on9Var.d);
                    return;
                } catch (RemoteException e) {
                    hed.f(e);
                    return;
                }
            default:
                on9 on9Var2 = (on9) gt2Var.a;
                on9Var2.getClass();
                try {
                    nff nffVar2 = (nff) on9Var2.c;
                    nffVar2.V(nffVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    hed.f(e2);
                    return;
                }
        }
    }
}
