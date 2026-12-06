package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class aga {
    public static final zi6 b = new zi6("Session", null);
    public final mnd a;

    public aga(Context context, String str, String str2) {
        mnd mndVar;
        try {
            mndVar = yjd.b(context).b0(str, str2, new wid(this));
        } catch (RemoteException | vl7 e) {
            yjd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", tkd.class.getSimpleName());
            mndVar = null;
        }
        this.a = mndVar;
    }

    public final String a() {
        r4f.e("Must be called from the main thread.");
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                zmd zmdVar = (zmd) mndVar;
                Parcel T = zmdVar.T(zmdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", mnd.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        r4f.e("Must be called from the main thread.");
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                zmd zmdVar = (zmd) mndVar;
                Parcel T = zmdVar.T(zmdVar.R(), 5);
                int i = ntd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", mnd.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        r4f.e("Must be called from the main thread.");
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                zmd zmdVar = (zmd) mndVar;
                Parcel T = zmdVar.T(zmdVar.R(), 6);
                int i = ntd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", mnd.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        mnd mndVar = this.a;
        if (mndVar == null) {
            return;
        }
        try {
            zmd zmdVar = (zmd) mndVar;
            Parcel R = zmdVar.R();
            R.writeInt(i);
            zmdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", mnd.class.getSimpleName());
        }
    }

    public final int e() {
        r4f.e("Must be called from the main thread.");
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                zmd zmdVar = (zmd) mndVar;
                Parcel T = zmdVar.T(zmdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    zmd zmdVar2 = (zmd) mndVar;
                    Parcel T2 = zmdVar2.T(zmdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", mnd.class.getSimpleName());
            }
        }
        return 0;
    }

    public final jp5 f() {
        mnd mndVar = this.a;
        if (mndVar != null) {
            try {
                zmd zmdVar = (zmd) mndVar;
                Parcel T = zmdVar.T(zmdVar.R(), 1);
                jp5 T2 = px7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", mnd.class.getSimpleName());
            }
        }
        return null;
    }
}
