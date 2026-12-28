package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class gha {
    public static final el6 b = new el6("Session", null);
    public final pcg a;

    public gha(Context context, String str, String str2) {
        pcg pcgVar;
        try {
            pcgVar = c9g.b(context).b0(str, str2, new d8g(this));
        } catch (RemoteException | nn7 e) {
            c9g.a.a(e, "Unable to call %s on %s.", "newSessionImpl", x9g.class.getSimpleName());
            pcgVar = null;
        }
        this.a = pcgVar;
    }

    public final String a() {
        dvh.e("Must be called from the main thread.");
        pcg pcgVar = this.a;
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", pcg.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        dvh.e("Must be called from the main thread.");
        pcg pcgVar = this.a;
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 5);
                int i = pig.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", pcg.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        dvh.e("Must be called from the main thread.");
        pcg pcgVar = this.a;
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 6);
                int i = pig.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", pcg.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        pcg pcgVar = this.a;
        if (pcgVar == null) {
            return;
        }
        try {
            ccg ccgVar = (ccg) pcgVar;
            Parcel R = ccgVar.R();
            R.writeInt(i);
            ccgVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", pcg.class.getSimpleName());
        }
    }

    public final int e() {
        dvh.e("Must be called from the main thread.");
        pcg pcgVar = this.a;
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    ccg ccgVar2 = (ccg) pcgVar;
                    Parcel T2 = ccgVar2.T(ccgVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", pcg.class.getSimpleName());
            }
        }
        return 0;
    }

    public final nr5 f() {
        pcg pcgVar = this.a;
        if (pcgVar != null) {
            try {
                ccg ccgVar = (ccg) pcgVar;
                Parcel T = ccgVar.T(ccgVar.R(), 1);
                nr5 T2 = oz7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", pcg.class.getSimpleName());
            }
        }
        return null;
    }
}
