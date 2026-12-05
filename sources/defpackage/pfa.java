package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class pfa {
    public static final ui6 b = new ui6("Session", null);
    public final hnd a;

    public pfa(Context context, String str, String str2) {
        hnd hndVar;
        try {
            hndVar = sjd.b(context).b0(str, str2, new qid(this));
        } catch (RemoteException | pl7 e) {
            sjd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", okd.class.getSimpleName());
            hndVar = null;
        }
        this.a = hndVar;
    }

    public final String a() {
        n4f.e("Must be called from the main thread.");
        hnd hndVar = this.a;
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", hnd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        n4f.e("Must be called from the main thread.");
        hnd hndVar = this.a;
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 5);
                int i = itd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", hnd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        n4f.e("Must be called from the main thread.");
        hnd hndVar = this.a;
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 6);
                int i = itd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", hnd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        hnd hndVar = this.a;
        if (hndVar == null) {
            return;
        }
        try {
            umd umdVar = (umd) hndVar;
            Parcel R = umdVar.R();
            R.writeInt(i);
            umdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", hnd.class.getSimpleName());
        }
    }

    public final int e() {
        n4f.e("Must be called from the main thread.");
        hnd hndVar = this.a;
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    umd umdVar2 = (umd) hndVar;
                    Parcel T2 = umdVar2.T(umdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", hnd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final dp5 f() {
        hnd hndVar = this.a;
        if (hndVar != null) {
            try {
                umd umdVar = (umd) hndVar;
                Parcel T = umdVar.T(umdVar.R(), 1);
                dp5 T2 = ix7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", hnd.class.getSimpleName());
            }
        }
        return null;
    }
}
