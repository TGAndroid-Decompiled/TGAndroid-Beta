package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class tca {
    public static final ii6 b = new ii6("Session", null);
    public final yng a;

    public tca(Context context, String str, String str2) {
        yng yngVar;
        try {
            yngVar = lkg.b(context).b0(str, str2, new mjg(this));
        } catch (RemoteException | mk7 e) {
            lkg.a.a(e, "Unable to call %s on %s.", "newSessionImpl", glg.class.getSimpleName());
            yngVar = null;
        }
        this.a = yngVar;
    }

    public final String a() {
        z6i.e("Must be called from the main thread.");
        yng yngVar = this.a;
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", yng.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        z6i.e("Must be called from the main thread.");
        yng yngVar = this.a;
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 5);
                int i = ytg.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", yng.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        z6i.e("Must be called from the main thread.");
        yng yngVar = this.a;
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 6);
                int i = ytg.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", yng.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        yng yngVar = this.a;
        if (yngVar == null) {
            return;
        }
        try {
            lng lngVar = (lng) yngVar;
            Parcel R = lngVar.R();
            R.writeInt(i);
            lngVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", yng.class.getSimpleName());
        }
    }

    public final int e() {
        z6i.e("Must be called from the main thread.");
        yng yngVar = this.a;
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    lng lngVar2 = (lng) yngVar;
                    Parcel T2 = lngVar2.T(lngVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", yng.class.getSimpleName());
            }
        }
        return 0;
    }

    public final jo5 f() {
        yng yngVar = this.a;
        if (yngVar != null) {
            try {
                lng lngVar = (lng) yngVar;
                Parcel T = lngVar.T(lngVar.R(), 1);
                jo5 T2 = nw7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", yng.class.getSimpleName());
            }
        }
        return null;
    }
}
