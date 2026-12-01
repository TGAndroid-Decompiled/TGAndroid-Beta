package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class pda {
    public static final oh6 b = new oh6("Session", null);
    public final okd a;

    public pda(Context context, String str, String str2) {
        okd okdVar;
        try {
            okdVar = bhd.b(context).b0(str, str2, new zfd(this));
        } catch (RemoteException | kk7 e) {
            bhd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", whd.class.getSimpleName());
            okdVar = null;
        }
        this.a = okdVar;
    }

    public final String a() {
        t1f.e("Must be called from the main thread.");
        okd okdVar = this.a;
        if (okdVar != null) {
            try {
                bkd bkdVar = (bkd) okdVar;
                Parcel T = bkdVar.T(bkdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", okd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        t1f.e("Must be called from the main thread.");
        okd okdVar = this.a;
        if (okdVar != null) {
            try {
                bkd bkdVar = (bkd) okdVar;
                Parcel T = bkdVar.T(bkdVar.R(), 5);
                int i = pqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", okd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        t1f.e("Must be called from the main thread.");
        okd okdVar = this.a;
        if (okdVar != null) {
            try {
                bkd bkdVar = (bkd) okdVar;
                Parcel T = bkdVar.T(bkdVar.R(), 6);
                int i = pqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", okd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        okd okdVar = this.a;
        if (okdVar == null) {
            return;
        }
        try {
            bkd bkdVar = (bkd) okdVar;
            Parcel R = bkdVar.R();
            R.writeInt(i);
            bkdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", okd.class.getSimpleName());
        }
    }

    public final int e() {
        t1f.e("Must be called from the main thread.");
        okd okdVar = this.a;
        if (okdVar != null) {
            try {
                bkd bkdVar = (bkd) okdVar;
                Parcel T = bkdVar.T(bkdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    bkd bkdVar2 = (bkd) okdVar;
                    Parcel T2 = bkdVar2.T(bkdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", okd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final ao5 f() {
        okd okdVar = this.a;
        if (okdVar != null) {
            try {
                bkd bkdVar = (bkd) okdVar;
                Parcel T = bkdVar.T(bkdVar.R(), 1);
                ao5 T2 = fv7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", okd.class.getSimpleName());
            }
        }
        return null;
    }
}
