package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
public abstract class aqa {
    public static final jq6 b = new jq6("Session", null);
    public final m0e a;

    public aqa(Context context, String str, String str2) {
        m0e m0eVar;
        try {
            m0eVar = axd.b(context).b0(str, str2, new bwd(this));
        } catch (RemoteException | it7 e) {
            axd.a.a(e, "Unable to call %s on %s.", "newSessionImpl", vxd.class.getSimpleName());
            m0eVar = null;
        }
        this.a = m0eVar;
    }

    public final String a() {
        mif.e("Must be called from the main thread.");
        m0e m0eVar = this.a;
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 3);
                String readString = T.readString();
                T.recycle();
                return readString;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionId", m0e.class.getSimpleName());
            }
        }
        return null;
    }

    public final boolean b() {
        boolean z;
        mif.e("Must be called from the main thread.");
        m0e m0eVar = this.a;
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 5);
                int i = l6e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnected", m0e.class.getSimpleName());
            }
        }
        return false;
    }

    public final boolean c() {
        boolean z;
        mif.e("Must be called from the main thread.");
        m0e m0eVar = this.a;
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 6);
                int i = l6e.a;
                if (T.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                T.recycle();
                return z;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "isConnecting", m0e.class.getSimpleName());
            }
        }
        return false;
    }

    public final void d(int i) {
        m0e m0eVar = this.a;
        if (m0eVar == null) {
            return;
        }
        try {
            zzd zzdVar = (zzd) m0eVar;
            Parcel R = zzdVar.R();
            R.writeInt(i);
            zzdVar.V(R, 13);
        } catch (RemoteException e) {
            b.a(e, "Unable to call %s on %s.", "notifySessionEnded", m0e.class.getSimpleName());
        }
    }

    public final int e() {
        mif.e("Must be called from the main thread.");
        m0e m0eVar = this.a;
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 17);
                int readInt = T.readInt();
                T.recycle();
                if (readInt >= 211100000) {
                    zzd zzdVar2 = (zzd) m0eVar;
                    Parcel T2 = zzdVar2.T(zzdVar2.R(), 18);
                    int readInt2 = T2.readInt();
                    T2.recycle();
                    return readInt2;
                }
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getSessionStartType", m0e.class.getSimpleName());
            }
        }
        return 0;
    }

    public final ew5 f() {
        m0e m0eVar = this.a;
        if (m0eVar != null) {
            try {
                zzd zzdVar = (zzd) m0eVar;
                Parcel T = zzdVar.T(zzdVar.R(), 1);
                ew5 T2 = l58.T(T.readStrongBinder());
                T.recycle();
                return T2;
            } catch (RemoteException e) {
                b.a(e, "Unable to call %s on %s.", "getWrappedObject", m0e.class.getSimpleName());
            }
        }
        return null;
    }
}
