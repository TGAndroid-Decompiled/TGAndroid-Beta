package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import j$.util.Objects;
public final class h8g {
    public final byte a;
    public final us2 b;

    public h8g(us2 us2Var, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                Objects.requireNonNull(us2Var);
                this.b = us2Var;
                return;
            default:
                Objects.requireNonNull(us2Var);
                this.b = us2Var;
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
        us2 us2Var = this.b;
        switch (b) {
            case 0:
                sbg sbgVar = (sbg) us2Var.a;
                p8a p8aVar = (p8a) sbgVar.b;
                e2i e2iVar = (e2i) sbgVar.c;
                try {
                    Bundle bundle = new Bundle();
                    Parcel R = e2iVar.R();
                    smg.b(R, bundle);
                    e2iVar.V(R, 2);
                    ong.b(bundle, null);
                    Parcel Q = e2iVar.Q(e2iVar.R(), 8);
                    pr5 T = u08.T(Q.readStrongBinder());
                    Q.recycle();
                    sbgVar.d = (View) u08.U(T);
                    p8aVar.removeAllViews();
                    p8aVar.addView((View) sbgVar.d);
                    return;
                } catch (RemoteException e) {
                    i3g.k(e);
                    return;
                }
            default:
                sbg sbgVar2 = (sbg) us2Var.a;
                sbgVar2.getClass();
                try {
                    e2i e2iVar2 = (e2i) sbgVar2.c;
                    e2iVar2.V(e2iVar2.R(), 3);
                    return;
                } catch (RemoteException e2) {
                    i3g.k(e2);
                    return;
                }
        }
    }
}
