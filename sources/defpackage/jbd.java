package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class jbd {
    public final byte a;
    public final m1c b;

    public jbd(m1c m1cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(m1cVar);
                this.b = m1cVar;
                return;
            default:
                Objects.requireNonNull(m1cVar);
                this.b = m1cVar;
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
        m1c m1cVar = this.b;
        switch (b) {
            case 0:
                er9 er9Var = (er9) m1cVar.b;
                st stVar = (st) er9Var.b;
                q5f q5fVar = (q5f) er9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = q5fVar.R();
                    ypd.b(R, bundle);
                    q5fVar.V(R, 2);
                    uqd.b(bundle, null);
                    Parcel Q = q5fVar.Q(q5fVar.R(), 8);
                    dn5 T = eu7.T(Q.readStrongBinder());
                    Q.recycle();
                    er9Var.d = (View) eu7.U(T);
                    stVar.removeAllViews();
                    stVar.addView((View) er9Var.d);
                    return;
                } catch (RemoteException e) {
                    p4d.k(e);
                    return;
                }
            default:
                er9 er9Var2 = (er9) m1cVar.b;
                er9Var2.getClass();
                try {
                    q5f q5fVar2 = (q5f) er9Var2.c;
                    q5fVar2.V(q5fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    p4d.k(e2);
                    return;
                }
        }
    }
}
