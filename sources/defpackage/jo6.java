package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class jo6 {
    public final tfd a;

    public jo6(tfd tfdVar) {
        w1f.h(tfdVar);
        this.a = tfdVar;
    }

    public final void a(tr9 tr9Var) {
        try {
            yrf yrfVar = (yrf) this.a;
            Parcel R = yrfVar.R();
            brd.c(R, (bo5) tr9Var.b);
            yrfVar.V(R, 18);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof jo6)) {
            return false;
        }
        try {
            tfd tfdVar = this.a;
            tfd tfdVar2 = ((jo6) obj).a;
            yrf yrfVar = (yrf) tfdVar;
            Parcel R = yrfVar.R();
            brd.c(R, tfdVar2);
            Parcel Q = yrfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            s5d.k(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            yrf yrfVar = (yrf) this.a;
            Parcel Q = yrfVar.Q(yrfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0;
        }
    }
}
