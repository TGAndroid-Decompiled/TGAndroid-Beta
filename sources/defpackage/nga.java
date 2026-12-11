package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class nga {
    public static final dk6 b = new dk6("Session", null);
    public final ynd a;

    public nga(Context context, String str, String str2) {
        ynd yndVar;
        try {
            yndVar = jkd.b(context).b0(str, str2, new hjd(this));
        } catch (RemoteException | om7 e) {
            jkd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", fld.class.getSimpleName());
            yndVar = null;
        }
        this.a = yndVar;
    }

    public final String a() {
        f5f.e("Must be called from the main thread.");
        ynd yndVar = this.a;
        if (yndVar != null) {
            try {
                lnd lndVar = (lnd) yndVar;
                Parcel T = lndVar.T(lndVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", ynd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        f5f.e("Must be called from the main thread.");
        ynd yndVar = this.a;
        if (yndVar != null) {
            try {
                lnd lndVar = (lnd) yndVar;
                Parcel T = lndVar.T(lndVar.R(), 5);
                int i = ztd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", ynd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        f5f.e("Must be called from the main thread.");
        ynd yndVar = this.a;
        if (yndVar != null) {
            try {
                lnd lndVar = (lnd) yndVar;
                Parcel T = lndVar.T(lndVar.R(), 6);
                int i = ztd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", ynd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        ynd yndVar = this.a;
        if (yndVar == null) {
            return;
        }
        try {
            lnd lndVar = (lnd) yndVar;
            Parcel R = lndVar.R();
            R.writeInt(i);
            lndVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", ynd.class.getSimpleName());
        }
    }

    public final int e() {
        f5f.e("Must be called from the main thread.");
        ynd yndVar = this.a;
        if (yndVar != null) {
            try {
                lnd lndVar = (lnd) yndVar;
                Parcel T = lndVar.T(lndVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    lnd lndVar2 = (lnd) yndVar;
                    Parcel T2 = lndVar2.T(lndVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", ynd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final mq5 f() {
        ynd yndVar = this.a;
        if (yndVar != null) {
            try {
                lnd lndVar = (lnd) yndVar;
                Parcel T = lndVar.T(lndVar.R(), 1);
                mq5 T2 = hy7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", ynd.class.getSimpleName());
            }
        }
        return null;
    }
}
