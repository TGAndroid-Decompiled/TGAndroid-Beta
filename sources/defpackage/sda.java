package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class sda {
    public static final ph6 b = new ph6("Session", null);
    public final rkd a;

    public sda(Context context, String str, String str2) {
        rkd rkdVar;
        try {
            rkdVar = ehd.b(context).b0(str, str2, new cgd(this));
        } catch (RemoteException | lk7 e) {
            ehd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", zhd.class.getSimpleName());
            rkdVar = null;
        }
        this.a = rkdVar;
    }

    public final String a() {
        w1f.e("Must be called from the main thread.");
        rkd rkdVar = this.a;
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", rkd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        w1f.e("Must be called from the main thread.");
        rkd rkdVar = this.a;
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 5);
                int i = sqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", rkd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        w1f.e("Must be called from the main thread.");
        rkd rkdVar = this.a;
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 6);
                int i = sqd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", rkd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        rkd rkdVar = this.a;
        if (rkdVar == null) {
            return;
        }
        try {
            ekd ekdVar = (ekd) rkdVar;
            Parcel R = ekdVar.R();
            R.writeInt(i);
            ekdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", rkd.class.getSimpleName());
        }
    }

    public final int e() {
        w1f.e("Must be called from the main thread.");
        rkd rkdVar = this.a;
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    ekd ekdVar2 = (ekd) rkdVar;
                    Parcel T2 = ekdVar2.T(ekdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", rkd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final bo5 f() {
        rkd rkdVar = this.a;
        if (rkdVar != null) {
            try {
                ekd ekdVar = (ekd) rkdVar;
                Parcel T = ekdVar.T(ekdVar.R(), 1);
                bo5 T2 = iv7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", rkd.class.getSimpleName());
            }
        }
        return null;
    }
}
