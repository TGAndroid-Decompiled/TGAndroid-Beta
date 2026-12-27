package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class jra {
    public static final lr6 b = new lr6("Session", null);
    public final hmf a;

    public jra(Context context, String str, String str2) {
        hmf hmfVar;
        try {
            hmfVar = vif.b(context).b0(str, str2, new whf(this));
        } catch (RemoteException | qu7 e) {
            vif.a.a(e, "Unable to call %s on %s.", "newSessionImpl", qjf.class.getSimpleName());
            hmfVar = null;
        }
        this.a = hmfVar;
    }

    public final String a() {
        g4h.e("Must be called from the main thread.");
        hmf hmfVar = this.a;
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", hmf.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        g4h.e("Must be called from the main thread.");
        hmf hmfVar = this.a;
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 5);
                int i = hsf.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", hmf.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        g4h.e("Must be called from the main thread.");
        hmf hmfVar = this.a;
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 6);
                int i = hsf.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", hmf.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        hmf hmfVar = this.a;
        if (hmfVar == null) {
            return;
        }
        try {
            ulf ulfVar = (ulf) hmfVar;
            Parcel R = ulfVar.R();
            R.writeInt(i);
            ulfVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", hmf.class.getSimpleName());
        }
    }

    public final int e() {
        g4h.e("Must be called from the main thread.");
        hmf hmfVar = this.a;
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    ulf ulfVar2 = (ulf) hmfVar;
                    Parcel T2 = ulfVar2.T(ulfVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", hmf.class.getSimpleName());
            }
        }
        return 0;
    }

    public final cx5 f() {
        hmf hmfVar = this.a;
        if (hmfVar != null) {
            try {
                ulf ulfVar = (ulf) hmfVar;
                Parcel T = ulfVar.T(ulfVar.R(), 1);
                cx5 T2 = v68.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", hmf.class.getSimpleName());
            }
        }
        return null;
    }
}
