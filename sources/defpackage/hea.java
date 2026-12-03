package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class hea {
    public static final ii6 b = new ii6("Session", null);
    public final rld a;

    public hea(Context context, String str, String str2) {
        rld rldVar;
        try {
            rldVar = did.b(context).b0(str, str2, new bhd(this));
        } catch (RemoteException | dl7 e) {
            did.a.a(e, "Unable to call %s on %s.", "newSessionImpl", yid.class.getSimpleName());
            rldVar = null;
        }
        this.a = rldVar;
    }

    public final String a() {
        u2f.e("Must be called from the main thread.");
        rld rldVar = this.a;
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", rld.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        u2f.e("Must be called from the main thread.");
        rld rldVar = this.a;
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 5);
                int i = srd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", rld.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        u2f.e("Must be called from the main thread.");
        rld rldVar = this.a;
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 6);
                int i = srd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", rld.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        rld rldVar = this.a;
        if (rldVar == null) {
            return;
        }
        try {
            eld eldVar = (eld) rldVar;
            Parcel R = eldVar.R();
            R.writeInt(i);
            eldVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", rld.class.getSimpleName());
        }
    }

    public final int e() {
        u2f.e("Must be called from the main thread.");
        rld rldVar = this.a;
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    eld eldVar2 = (eld) rldVar;
                    Parcel T2 = eldVar2.T(eldVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", rld.class.getSimpleName());
            }
        }
        return 0;
    }

    public final uo5 f() {
        rld rldVar = this.a;
        if (rldVar != null) {
            try {
                eld eldVar = (eld) rldVar;
                Parcel T = eldVar.T(eldVar.R(), 1);
                uo5 T2 = yv7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", rld.class.getSimpleName());
            }
        }
        return null;
    }
}
