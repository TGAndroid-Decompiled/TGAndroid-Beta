package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class iea {
    public static final ji6 b = new ji6("Session", null);
    public final sld a;

    public iea(Context context, String str, String str2) {
        sld sldVar;
        try {
            sldVar = eid.b(context).b0(str, str2, new chd(this));
        } catch (RemoteException | el7 e) {
            eid.a.a(e, "Unable to call %s on %s.", "newSessionImpl", zid.class.getSimpleName());
            sldVar = null;
        }
        this.a = sldVar;
    }

    public final String a() {
        v2f.e("Must be called from the main thread.");
        sld sldVar = this.a;
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", sld.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        v2f.e("Must be called from the main thread.");
        sld sldVar = this.a;
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 5);
                int i = trd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", sld.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        v2f.e("Must be called from the main thread.");
        sld sldVar = this.a;
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 6);
                int i = trd.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", sld.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        sld sldVar = this.a;
        if (sldVar == null) {
            return;
        }
        try {
            fld fldVar = (fld) sldVar;
            Parcel R = fldVar.R();
            R.writeInt(i);
            fldVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", sld.class.getSimpleName());
        }
    }

    public final int e() {
        v2f.e("Must be called from the main thread.");
        sld sldVar = this.a;
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    fld fldVar2 = (fld) sldVar;
                    Parcel T2 = fldVar2.T(fldVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", sld.class.getSimpleName());
            }
        }
        return 0;
    }

    public final vo5 f() {
        sld sldVar = this.a;
        if (sldVar != null) {
            try {
                fld fldVar = (fld) sldVar;
                Parcel T = fldVar.T(fldVar.R(), 1);
                vo5 T2 = zv7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", sld.class.getSimpleName());
            }
        }
        return null;
    }
}
