package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class def {
    public final byte a;
    public final iv2 b;

    public def(iv2 iv2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(iv2Var);
                this.b = iv2Var;
                return;
            default:
                Objects.requireNonNull(iv2Var);
                this.b = iv2Var;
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
        iv2 iv2Var = this.b;
        switch (b) {
            case 0:
                sh8 sh8Var = (sh8) iv2Var.a;
                pga pgaVar = (pga) sh8Var.b;
                e8h e8hVar = (e8h) sh8Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = e8hVar.R();
                    qsf.b(R, bundle);
                    e8hVar.V(R, 2);
                    mtf.b(bundle, null);
                    Parcel Q = e8hVar.Q(e8hVar.R(), 8);
                    cx5 T = v68.T(Q.readStrongBinder());
                    Q.recycle();
                    sh8Var.d = (View) v68.U(T);
                    pgaVar.removeAllViews();
                    pgaVar.addView((View) sh8Var.d);
                    return;
                } catch (RemoteException e) {
                    yaf.j(e);
                    return;
                }
            default:
                sh8 sh8Var2 = (sh8) iv2Var.a;
                sh8Var2.getClass();
                try {
                    e8h e8hVar2 = (e8h) sh8Var2.c;
                    e8hVar2.V(e8hVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    yaf.j(e2);
                    return;
                }
        }
    }
}
