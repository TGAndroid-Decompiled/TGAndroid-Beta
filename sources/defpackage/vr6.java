package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class vr6 {
    public final bld a;

    public vr6(bld bldVar) {
        j7f.h(bldVar);
        this.a = bldVar;
    }

    public final void a(el0 el0Var) {
        bld bldVar = this.a;
        try {
            jr5 jr5Var = el0Var.a;
            hxf hxfVar = (hxf) bldVar;
            Parcel R = hxfVar.R();
            jwd.c(R, jr5Var);
            hxfVar.V(R, 18);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof vr6)) {
            return false;
        }
        try {
            bld bldVar = this.a;
            bld bldVar2 = ((vr6) obj).a;
            hxf hxfVar = (hxf) bldVar;
            Parcel R = hxfVar.R();
            jwd.c(R, bldVar2);
            Parcel Q = hxfVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            xad.g(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            hxf hxfVar = (hxf) this.a;
            Parcel Q = hxfVar.Q(hxfVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            xad.g(e);
            return 0;
        }
    }
}
