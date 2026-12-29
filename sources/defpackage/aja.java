package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class aja {
    public static final zl6 b = new zl6("Session", null);
    public final jgg a;

    public aja(Context context, String str, String str2) {
        jgg jggVar;
        try {
            jggVar = wcg.b(context).b0(str, str2, new xbg(this));
        } catch (RemoteException | so7 e) {
            wcg.a.a(e, "Unable to call %s on %s.", "newSessionImpl", rdg.class.getSimpleName());
            jggVar = null;
        }
        this.a = jggVar;
    }

    public final String a() {
        ryh.e("Must be called from the main thread.");
        jgg jggVar = this.a;
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", jgg.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        ryh.e("Must be called from the main thread.");
        jgg jggVar = this.a;
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 5);
                int i = jmg.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", jgg.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        ryh.e("Must be called from the main thread.");
        jgg jggVar = this.a;
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 6);
                int i = jmg.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", jgg.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        jgg jggVar = this.a;
        if (jggVar == null) {
            return;
        }
        try {
            wfg wfgVar = (wfg) jggVar;
            Parcel R = wfgVar.R();
            R.writeInt(i);
            wfgVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", jgg.class.getSimpleName());
        }
    }

    public final int e() {
        ryh.e("Must be called from the main thread.");
        jgg jggVar = this.a;
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    wfg wfgVar2 = (wfg) jggVar;
                    Parcel T2 = wfgVar2.T(wfgVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", jgg.class.getSimpleName());
            }
        }
        return 0;
    }

    public final pr5 f() {
        jgg jggVar = this.a;
        if (jggVar != null) {
            try {
                wfg wfgVar = (wfg) jggVar;
                Parcel T = wfgVar.T(wfgVar.R(), 1);
                pr5 T2 = u08.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", jgg.class.getSimpleName());
            }
        }
        return null;
    }
}
