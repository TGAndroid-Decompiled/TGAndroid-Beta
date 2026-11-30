package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class iba {
    public static final mf6 b = new mf6("Session", null);
    public final whd a;

    public iba(Context context, String str, String str2) {
        whd whdVar;
        try {
            whdVar = jed.b(context).b0(str, str2, new hdd(this));
        } catch (RemoteException | hi7 e) {
            jed.a.a(e, "Unable to call %s on %s.", "newSessionImpl", efd.class.getSimpleName());
            whdVar = null;
        }
        this.a = whdVar;
    }

    public final String a() {
        vye.e("Must be called from the main thread.");
        whd whdVar = this.a;
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T = jhdVar.T(jhdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", whd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        vye.e("Must be called from the main thread.");
        whd whdVar = this.a;
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T = jhdVar.T(jhdVar.R(), 5);
                int i = xnd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", whd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        vye.e("Must be called from the main thread.");
        whd whdVar = this.a;
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T = jhdVar.T(jhdVar.R(), 6);
                int i = xnd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", whd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        whd whdVar = this.a;
        if (whdVar == null) {
            return;
        }
        try {
            jhd jhdVar = (jhd) whdVar;
            Parcel R = jhdVar.R();
            R.writeInt(i);
            jhdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", whd.class.getSimpleName());
        }
    }

    public final int e() {
        vye.e("Must be called from the main thread.");
        whd whdVar = this.a;
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T = jhdVar.T(jhdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    jhd jhdVar2 = (jhd) whdVar;
                    Parcel T2 = jhdVar2.T(jhdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", whd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final zl5 f() {
        whd whdVar = this.a;
        if (whdVar != null) {
            try {
                jhd jhdVar = (jhd) whdVar;
                Parcel T = jhdVar.T(jhdVar.R(), 1);
                zl5 T2 = ws7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", whd.class.getSimpleName());
            }
        }
        return null;
    }
}
