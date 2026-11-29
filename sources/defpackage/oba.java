package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class oba {
    public static final hg6 b = new hg6("Session", null);
    public final iid a;

    public oba(Context context, String str, String str2) {
        iid iidVar;
        try {
            iidVar = ved.b(context).b0(str, str2, new tdd(this));
        } catch (RemoteException | dj7 e) {
            ved.a.a(e, "Unable to call %s on %s.", "newSessionImpl", qfd.class.getSimpleName());
            iidVar = null;
        }
        this.a = iidVar;
    }

    public final String a() {
        hze.e("Must be called from the main thread.");
        iid iidVar = this.a;
        if (iidVar != null) {
            try {
                vhd vhdVar = (vhd) iidVar;
                Parcel T = vhdVar.T(vhdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", iid.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        hze.e("Must be called from the main thread.");
        iid iidVar = this.a;
        if (iidVar != null) {
            try {
                vhd vhdVar = (vhd) iidVar;
                Parcel T = vhdVar.T(vhdVar.R(), 5);
                int i = jod.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", iid.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        hze.e("Must be called from the main thread.");
        iid iidVar = this.a;
        if (iidVar != null) {
            try {
                vhd vhdVar = (vhd) iidVar;
                Parcel T = vhdVar.T(vhdVar.R(), 6);
                int i = jod.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", iid.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        iid iidVar = this.a;
        if (iidVar == null) {
            return;
        }
        try {
            vhd vhdVar = (vhd) iidVar;
            Parcel R = vhdVar.R();
            R.writeInt(i);
            vhdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", iid.class.getSimpleName());
        }
    }

    public final int e() {
        hze.e("Must be called from the main thread.");
        iid iidVar = this.a;
        if (iidVar != null) {
            try {
                vhd vhdVar = (vhd) iidVar;
                Parcel T = vhdVar.T(vhdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    vhd vhdVar2 = (vhd) iidVar;
                    Parcel T2 = vhdVar2.T(vhdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", iid.class.getSimpleName());
            }
        }
        return 0;
    }

    public final um5 f() {
        iid iidVar = this.a;
        if (iidVar != null) {
            try {
                vhd vhdVar = (vhd) iidVar;
                Parcel T = vhdVar.T(vhdVar.R(), 1);
                um5 T2 = gt7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", iid.class.getSimpleName());
            }
        }
        return null;
    }
}
