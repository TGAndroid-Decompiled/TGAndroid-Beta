package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class oca {
    public static final rg6 b = new rg6("Session", null);
    public final ojd a;

    public oca(Context context, String str, String str2) {
        ojd ojdVar;
        try {
            ojdVar = bgd.b(context).b0(str, str2, new zed(this));
        } catch (RemoteException | kj7 e) {
            bgd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", wgd.class.getSimpleName());
            ojdVar = null;
        }
        this.a = ojdVar;
    }

    public final String a() {
        r0f.e("Must be called from the main thread.");
        ojd ojdVar = this.a;
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", ojd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        r0f.e("Must be called from the main thread.");
        ojd ojdVar = this.a;
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 5);
                int i = ppd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", ojd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        r0f.e("Must be called from the main thread.");
        ojd ojdVar = this.a;
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 6);
                int i = ppd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", ojd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        ojd ojdVar = this.a;
        if (ojdVar == null) {
            return;
        }
        try {
            bjd bjdVar = (bjd) ojdVar;
            Parcel R = bjdVar.R();
            R.writeInt(i);
            bjdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", ojd.class.getSimpleName());
        }
    }

    public final int e() {
        r0f.e("Must be called from the main thread.");
        ojd ojdVar = this.a;
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    bjd bjdVar2 = (bjd) ojdVar;
                    Parcel T2 = bjdVar2.T(bjdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", ojd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final dn5 f() {
        ojd ojdVar = this.a;
        if (ojdVar != null) {
            try {
                bjd bjdVar = (bjd) ojdVar;
                Parcel T = bjdVar.T(bjdVar.R(), 1);
                dn5 T2 = eu7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", ojd.class.getSimpleName());
            }
        }
        return null;
    }
}
