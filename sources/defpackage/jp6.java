package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
public final class jp6 {
    public final djg a;

    public jp6(djg djgVar) {
        z6i.h(djgVar);
        this.a = djgVar;
    }

    public final void a(tm6 tm6Var) {
        try {
            wui wuiVar = (wui) this.a;
            Parcel R = wuiVar.R();
            hug.c(R, (jo5) tm6Var.b);
            wuiVar.V(R, 18);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (!(obj instanceof jp6)) {
            return false;
        }
        try {
            djg djgVar = this.a;
            djg djgVar2 = ((jp6) obj).a;
            wui wuiVar = (wui) djgVar;
            Parcel R = wuiVar.R();
            hug.c(R, djgVar2);
            Parcel Q = wuiVar.Q(R, 16);
            if (Q.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            Q.recycle();
            return z;
        } catch (RemoteException e) {
            scg.j(e);
            return false;
        }
    }

    public final int hashCode() {
        try {
            wui wuiVar = (wui) this.a;
            Parcel Q = wuiVar.Q(wuiVar.R(), 17);
            int readInt = Q.readInt();
            Q.recycle();
            return readInt;
        } catch (RemoteException e) {
            scg.j(e);
            return 0;
        }
    }
}
