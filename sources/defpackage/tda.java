package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class tda {
    public static final oh6 b = new oh6("Session", null);
    public final skd a;

    public tda(Context context, String str, String str2) {
        skd skdVar;
        try {
            skdVar = fhd.b(context).b0(str, str2, new dgd(this));
        } catch (RemoteException | lk7 e) {
            fhd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", aid.class.getSimpleName());
            skdVar = null;
        }
        this.a = skdVar;
    }

    public final String a() {
        x1f.e("Must be called from the main thread.");
        skd skdVar = this.a;
        if (skdVar != null) {
            try {
                fkd fkdVar = (fkd) skdVar;
                Parcel T = fkdVar.T(fkdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", skd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        x1f.e("Must be called from the main thread.");
        skd skdVar = this.a;
        if (skdVar != null) {
            try {
                fkd fkdVar = (fkd) skdVar;
                Parcel T = fkdVar.T(fkdVar.R(), 5);
                int i = tqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", skd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        x1f.e("Must be called from the main thread.");
        skd skdVar = this.a;
        if (skdVar != null) {
            try {
                fkd fkdVar = (fkd) skdVar;
                Parcel T = fkdVar.T(fkdVar.R(), 6);
                int i = tqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", skd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        skd skdVar = this.a;
        if (skdVar == null) {
            return;
        }
        try {
            fkd fkdVar = (fkd) skdVar;
            Parcel R = fkdVar.R();
            R.writeInt(i);
            fkdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", skd.class.getSimpleName());
        }
    }

    public final int e() {
        x1f.e("Must be called from the main thread.");
        skd skdVar = this.a;
        if (skdVar != null) {
            try {
                fkd fkdVar = (fkd) skdVar;
                Parcel T = fkdVar.T(fkdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    fkd fkdVar2 = (fkd) skdVar;
                    Parcel T2 = fkdVar2.T(fkdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", skd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final ao5 f() {
        skd skdVar = this.a;
        if (skdVar != null) {
            try {
                fkd fkdVar = (fkd) skdVar;
                Parcel T = fkdVar.T(fkdVar.R(), 1);
                ao5 T2 = jv7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", skd.class.getSimpleName());
            }
        }
        return null;
    }
}
