package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class vga {
    public static final ek6 b = new ek6("Session", null);
    public final fod a;

    public vga(Context context, String str, String str2) {
        fod fodVar;
        try {
            fodVar = rkd.b(context).b0(str, str2, new pjd(this));
        } catch (RemoteException | bn7 e) {
            rkd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", mld.class.getSimpleName());
            fodVar = null;
        }
        this.a = fodVar;
    }

    public final String a() {
        o5f.e("Must be called from the main thread.");
        fod fodVar = this.a;
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", fod.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        o5f.e("Must be called from the main thread.");
        fod fodVar = this.a;
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 5);
                int i = fud.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", fod.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        o5f.e("Must be called from the main thread.");
        fod fodVar = this.a;
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 6);
                int i = fud.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", fod.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        fod fodVar = this.a;
        if (fodVar == null) {
            return;
        }
        try {
            snd sndVar = (snd) fodVar;
            Parcel R = sndVar.R();
            R.writeInt(i);
            sndVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", fod.class.getSimpleName());
        }
    }

    public final int e() {
        o5f.e("Must be called from the main thread.");
        fod fodVar = this.a;
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    snd sndVar2 = (snd) fodVar;
                    Parcel T2 = sndVar2.T(sndVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", fod.class.getSimpleName());
            }
        }
        return 0;
    }

    public final nq5 f() {
        fod fodVar = this.a;
        if (fodVar != null) {
            try {
                snd sndVar = (snd) fodVar;
                Parcel T = sndVar.T(sndVar.R(), 1);
                nq5 T2 = uy7.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", fod.class.getSimpleName());
            }
        }
        return null;
    }
}
