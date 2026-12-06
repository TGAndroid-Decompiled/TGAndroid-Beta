package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class gfd {
    public final byte a;
    public final j5c b;

    public gfd(j5c j5cVar, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(j5cVar);
                this.b = j5cVar;
                return;
            default:
                Objects.requireNonNull(j5cVar);
                this.b = j5cVar;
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
        j5c j5cVar = this.b;
        switch (b) {
            case 0:
                ou9 ou9Var = (ou9) j5cVar.b;
                ku kuVar = (ku) ou9Var.b;
                m9f m9fVar = (m9f) ou9Var.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = m9fVar.R();
                    wtd.b(R, bundle);
                    m9fVar.V(R, 2);
                    sud.b(bundle, null);
                    Parcel Q = m9fVar.Q(m9fVar.R(), 8);
                    jp5 T = px7.T(Q.readStrongBinder());
                    Q.recycle();
                    ou9Var.d = (View) px7.U(T);
                    kuVar.removeAllViews();
                    kuVar.addView((View) ou9Var.d);
                    return;
                } catch (RemoteException e) {
                    i8d.j(e);
                    return;
                }
            default:
                ou9 ou9Var2 = (ou9) j5cVar.b;
                ou9Var2.getClass();
                try {
                    m9f m9fVar2 = (m9f) ou9Var2.c;
                    m9fVar2.V(m9fVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    i8d.j(e2);
                    return;
                }
        }
    }
}
