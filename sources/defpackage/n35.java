package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class n35 {
    public ap4 a;
    public HashMap b;
    public HashMap c;

    public final m35 a(mi4 mi4Var) {
        tfd tfdVar;
        ap4 ap4Var = this.a;
        ko6 ko6Var = (ko6) mi4Var.b;
        ap4Var.getClass();
        jo6 jo6Var = null;
        try {
            w1f.i(ko6Var, "MarkerOptions must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, ko6Var);
            Parcel Q = kgeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = fsf.b;
            if (readStrongBinder == null) {
                tfdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof tfd) {
                    tfdVar = (tfd) queryLocalInterface;
                } else {
                    tfdVar = new n9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (tfdVar != 0) {
                jo6Var = new jo6(tfdVar);
            }
            m35 m35Var = new m35(jo6Var);
            this.b.put(jo6Var, m35Var);
            return m35Var;
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final void b(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.c(R, (bo5) m25Var.a);
            kgeVar.V(R, 5);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void c(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.c(R, (bo5) m25Var.a);
            R.writeInt(500);
            brd.c(R, null);
            kgeVar.V(R, 7);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final m16 d() {
        CameraPosition createFromParcel;
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = brd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new m16(new bn5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final float e() {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel Q = kgeVar.Q(kgeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            s5d.k(e);
            return 0.0f;
        }
    }

    public final fo3 g() {
        Object n9dVar;
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            ac9 ac9Var = (ac9) ap4Var.c;
            if (ac9Var == null) {
                kge kgeVar = (kge) ap4Var.b;
                Parcel Q = kgeVar.Q(kgeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    n9dVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof qqd) {
                        n9dVar = (qqd) queryLocalInterface;
                    } else {
                        n9dVar = new n9d(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                ac9Var = new ac9(n9dVar, (byte) 19);
                ap4Var.c = ac9Var;
            }
            fo3 fo3Var = new fo3((byte) 9, false);
            fo3Var.b = ac9Var;
            return fo3Var;
        } catch (RemoteException e) {
            s5d.k(e);
            return null;
        }
    }

    public final void h(tm5 tm5Var) {
        ap4 ap4Var = this.a;
        m25 m25Var = ((k35) tm5Var).a;
        ap4Var.getClass();
        try {
            w1f.i(m25Var, "CameraUpdate must not be null.");
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.c(R, (bo5) m25Var.a);
            kgeVar.V(R, 4);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void i(xm5 xm5Var) {
        rn6 rn6Var;
        ap4 ap4Var = this.a;
        if (xm5Var == null) {
            rn6Var = null;
        } else {
            rn6Var = ((o35) xm5Var).a;
        }
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            brd.b(R, rn6Var);
            Parcel Q = kgeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void j(int i) {
        ap4 ap4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                ap4Var.e0(4);
                return;
            }
            ap4Var.e0(2);
            return;
        }
        ap4Var.e0(1);
    }

    public final void k(boolean z) {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            int i = brd.a;
            R.writeInt(z ? 1 : 0);
            kgeVar.V(R, 22);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void l(cn5 cn5Var) {
        ap4 ap4Var = this.a;
        u25 u25Var = new u25(cn5Var, (byte) 6);
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            cfd cfdVar = new cfd(u25Var, 0);
            Parcel R = kgeVar.R();
            brd.c(R, cfdVar);
            kgeVar.V(R, 96);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void m(x22 x22Var) {
        ap4 ap4Var = this.a;
        u25 u25Var = new u25(this, x22Var);
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            cfd cfdVar = new cfd(u25Var);
            Parcel R = kgeVar.R();
            brd.c(R, cfdVar);
            kgeVar.V(R, 30);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        ap4 ap4Var = this.a;
        ap4Var.getClass();
        try {
            kge kgeVar = (kge) ap4Var.b;
            Parcel R = kgeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            kgeVar.V(R, 39);
        } catch (RemoteException e) {
            s5d.k(e);
        }
    }
}
