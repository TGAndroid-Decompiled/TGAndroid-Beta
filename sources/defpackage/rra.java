package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class rra {
    public static final sr6 b = new sr6("Session", null);
    public final a3e a;

    public rra(Context context, String str, String str2) {
        a3e a3eVar;
        try {
            a3eVar = ozd.b(context).b0(str, str2, new pyd(this));
        } catch (RemoteException | uu7 e) {
            ozd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", j0e.class.getSimpleName());
            a3eVar = null;
        }
        this.a = a3eVar;
    }

    public final String a() {
        zkf.e("Must be called from the main thread.");
        a3e a3eVar = this.a;
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", a3e.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        zkf.e("Must be called from the main thread.");
        a3e a3eVar = this.a;
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 5);
                int i = a9e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", a3e.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        zkf.e("Must be called from the main thread.");
        a3e a3eVar = this.a;
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 6);
                int i = a9e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", a3e.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        a3e a3eVar = this.a;
        if (a3eVar == null) {
            return;
        }
        try {
            n2e n2eVar = (n2e) a3eVar;
            Parcel R = n2eVar.R();
            R.writeInt(i);
            n2eVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", a3e.class.getSimpleName());
        }
    }

    public final int e() {
        zkf.e("Must be called from the main thread.");
        a3e a3eVar = this.a;
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    n2e n2eVar2 = (n2e) a3eVar;
                    Parcel T2 = n2eVar2.T(n2eVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", a3e.class.getSimpleName());
            }
        }
        return 0;
    }

    public final lx5 f() {
        a3e a3eVar = this.a;
        if (a3eVar != null) {
            try {
                n2e n2eVar = (n2e) a3eVar;
                Parcel T = n2eVar.T(n2eVar.R(), 1);
                lx5 T2 = a78.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", a3e.class.getSimpleName());
            }
        }
        return null;
    }
}
