package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class bia {
    public static final cl6 b = new cl6("Session", null);
    public final cqd a;

    public bia(Context context, String str, String str2) {
        cqd cqdVar;
        try {
            cqdVar = omd.b(context).b0(str, str2, new mld(this));
        } catch (RemoteException | pn7 e) {
            omd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", jnd.class.getSimpleName());
            cqdVar = null;
        }
        this.a = cqdVar;
    }

    public final String a() {
        l7f.e("Must be called from the main thread.");
        cqd cqdVar = this.a;
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", cqd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        l7f.e("Must be called from the main thread.");
        cqd cqdVar = this.a;
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 5);
                int i = cwd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", cqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        l7f.e("Must be called from the main thread.");
        cqd cqdVar = this.a;
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 6);
                int i = cwd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", cqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        cqd cqdVar = this.a;
        if (cqdVar == null) {
            return;
        }
        try {
            ppd ppdVar = (ppd) cqdVar;
            Parcel R = ppdVar.R();
            R.writeInt(i);
            ppdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", cqd.class.getSimpleName());
        }
    }

    public final int e() {
        l7f.e("Must be called from the main thread.");
        cqd cqdVar = this.a;
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    ppd ppdVar2 = (ppd) cqdVar;
                    Parcel T2 = ppdVar2.T(ppdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", cqd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final kr5 f() {
        cqd cqdVar = this.a;
        if (cqdVar != null) {
            try {
                ppd ppdVar = (ppd) cqdVar;
                Parcel T = ppdVar.T(ppdVar.R(), 1);
                kr5 T2 = iz7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", cqd.class.getSimpleName());
            }
        }
        return null;
    }
}
