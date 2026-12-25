package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class rqa {
    public static final pr6 b = new pr6("Session", null);
    public final r1e a;

    public rqa(Context context, String str, String str2) {
        r1e r1eVar;
        try {
            r1eVar = fyd.b(context).b0(str, str2, new gxd(this));
        } catch (RemoteException | gu7 e) {
            fyd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", azd.class.getSimpleName());
            r1eVar = null;
        }
        this.a = r1eVar;
    }

    public final String a() {
        rjf.e("Must be called from the main thread.");
        r1e r1eVar = this.a;
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", r1e.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        rjf.e("Must be called from the main thread.");
        r1e r1eVar = this.a;
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 5);
                int i = r7e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", r1e.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        rjf.e("Must be called from the main thread.");
        r1e r1eVar = this.a;
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 6);
                int i = r7e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", r1e.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        r1e r1eVar = this.a;
        if (r1eVar == null) {
            return;
        }
        try {
            e1e e1eVar = (e1e) r1eVar;
            Parcel R = e1eVar.R();
            R.writeInt(i);
            e1eVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", r1e.class.getSimpleName());
        }
    }

    public final int e() {
        rjf.e("Must be called from the main thread.");
        r1e r1eVar = this.a;
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    e1e e1eVar2 = (e1e) r1eVar;
                    Parcel T2 = e1eVar2.T(e1eVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", r1e.class.getSimpleName());
            }
        }
        return 0;
    }

    public final hx5 f() {
        r1e r1eVar = this.a;
        if (r1eVar != null) {
            try {
                e1e e1eVar = (e1e) r1eVar;
                Parcel T = e1eVar.T(e1eVar.R(), 1);
                hx5 T2 = m68.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", r1e.class.getSimpleName());
            }
        }
        return null;
    }
}
