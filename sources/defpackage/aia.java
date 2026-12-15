package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class aia {
    public static final bl6 b = new bl6("Session", null);
    public final aqd a;

    public aia(Context context, String str, String str2) {
        aqd aqdVar;
        try {
            aqdVar = mmd.b(context).b0(str, str2, new kld(this));
        } catch (RemoteException | on7 e) {
            mmd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", hnd.class.getSimpleName());
            aqdVar = null;
        }
        this.a = aqdVar;
    }

    public final String a() {
        j7f.e("Must be called from the main thread.");
        aqd aqdVar = this.a;
        if (aqdVar != null) {
            try {
                npd npdVar = (npd) aqdVar;
                Parcel T = npdVar.T(npdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", aqd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        j7f.e("Must be called from the main thread.");
        aqd aqdVar = this.a;
        if (aqdVar != null) {
            try {
                npd npdVar = (npd) aqdVar;
                Parcel T = npdVar.T(npdVar.R(), 5);
                int i = awd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", aqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        j7f.e("Must be called from the main thread.");
        aqd aqdVar = this.a;
        if (aqdVar != null) {
            try {
                npd npdVar = (npd) aqdVar;
                Parcel T = npdVar.T(npdVar.R(), 6);
                int i = awd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", aqd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        aqd aqdVar = this.a;
        if (aqdVar == null) {
            return;
        }
        try {
            npd npdVar = (npd) aqdVar;
            Parcel R = npdVar.R();
            R.writeInt(i);
            npdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", aqd.class.getSimpleName());
        }
    }

    public final int e() {
        j7f.e("Must be called from the main thread.");
        aqd aqdVar = this.a;
        if (aqdVar != null) {
            try {
                npd npdVar = (npd) aqdVar;
                Parcel T = npdVar.T(npdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    npd npdVar2 = (npd) aqdVar;
                    Parcel T2 = npdVar2.T(npdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", aqd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final jr5 f() {
        aqd aqdVar = this.a;
        if (aqdVar != null) {
            try {
                npd npdVar = (npd) aqdVar;
                Parcel T = npdVar.T(npdVar.R(), 1);
                jr5 T2 = hz7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", aqd.class.getSimpleName());
            }
        }
        return null;
    }
}
