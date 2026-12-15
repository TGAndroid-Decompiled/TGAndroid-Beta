package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class dia {
    public static final el6 b = new el6("Session", null);
    public final eqd a;

    public dia(Context context, String str, String str2) {
        eqd eqdVar;
        try {
            eqdVar = qmd.b(context).b0(str, str2, new old(this));
        } catch (RemoteException | rn7 e) {
            qmd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", lnd.class.getSimpleName());
            eqdVar = null;
        }
        this.a = eqdVar;
    }

    public final String a() {
        n7f.e("Must be called from the main thread.");
        eqd eqdVar = this.a;
        if (eqdVar != null) {
            try {
                rpd rpdVar = (rpd) eqdVar;
                Parcel T = rpdVar.T(rpdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", eqd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        n7f.e("Must be called from the main thread.");
        eqd eqdVar = this.a;
        if (eqdVar != null) {
            try {
                rpd rpdVar = (rpd) eqdVar;
                Parcel T = rpdVar.T(rpdVar.R(), 5);
                int i = ewd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", eqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        n7f.e("Must be called from the main thread.");
        eqd eqdVar = this.a;
        if (eqdVar != null) {
            try {
                rpd rpdVar = (rpd) eqdVar;
                Parcel T = rpdVar.T(rpdVar.R(), 6);
                int i = ewd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", eqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        eqd eqdVar = this.a;
        if (eqdVar == null) {
            return;
        }
        try {
            rpd rpdVar = (rpd) eqdVar;
            Parcel R = rpdVar.R();
            R.writeInt(i);
            rpdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", eqd.class.getSimpleName());
        }
    }

    public final int e() {
        n7f.e("Must be called from the main thread.");
        eqd eqdVar = this.a;
        if (eqdVar != null) {
            try {
                rpd rpdVar = (rpd) eqdVar;
                Parcel T = rpdVar.T(rpdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    rpd rpdVar2 = (rpd) eqdVar;
                    Parcel T2 = rpdVar2.T(rpdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", eqd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final mr5 f() {
        eqd eqdVar = this.a;
        if (eqdVar != null) {
            try {
                rpd rpdVar = (rpd) eqdVar;
                Parcel T = rpdVar.T(rpdVar.R(), 1);
                mr5 T2 = kz7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", eqd.class.getSimpleName());
            }
        }
        return null;
    }
}
