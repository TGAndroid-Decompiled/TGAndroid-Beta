package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class p25 {
    public wn4 a;
    public HashMap b;
    public HashMap c;

    public final o25 a(yj3 yj3Var) {
        qed qedVar;
        wn4 wn4Var = this.a;
        mn6 mn6Var = (mn6) yj3Var.b;
        wn4Var.getClass();
        ln6 ln6Var = null;
        try {
            r0f.i(mn6Var, "MarkerOptions must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, mn6Var);
            Parcel Q = hfeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = drf.b;
            if (readStrongBinder == null) {
                qedVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof qed) {
                    qedVar = (qed) queryLocalInterface;
                } else {
                    qedVar = new k8d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (qedVar != 0) {
                ln6Var = new ln6(qedVar);
            }
            o25 o25Var = new o25(ln6Var);
            this.b.put(ln6Var, o25Var);
            return o25Var;
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void b(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.c(R, (dn5) o15Var.a);
            hfeVar.V(R, 5);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void c(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.c(R, (dn5) o15Var.a);
            R.writeInt(500);
            ypd.c(R, null);
            hfeVar.V(R, 7);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final o06 d() {
        CameraPosition createFromParcel;
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = ypd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new o06(new dm5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final float e() {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel Q = hfeVar.Q(hfeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p4d.k(e);
            return 0.0f;
        }
    }

    public final h44 g() {
        Object k8dVar;
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            eb9 eb9Var = (eb9) wn4Var.c;
            if (eb9Var == null) {
                hfe hfeVar = (hfe) wn4Var.b;
                Parcel Q = hfeVar.Q(hfeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    k8dVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof npd) {
                        k8dVar = (npd) queryLocalInterface;
                    } else {
                        k8dVar = new k8d(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                eb9Var = new eb9(k8dVar, (byte) 18);
                wn4Var.c = eb9Var;
            }
            h44 h44Var = new h44((byte) 8, false);
            h44Var.b = eb9Var;
            return h44Var;
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void h(vl5 vl5Var) {
        wn4 wn4Var = this.a;
        o15 o15Var = ((l25) vl5Var).a;
        wn4Var.getClass();
        try {
            r0f.i(o15Var, "CameraUpdate must not be null.");
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.c(R, (dn5) o15Var.a);
            hfeVar.V(R, 4);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void i(zl5 zl5Var) {
        tm6 tm6Var;
        wn4 wn4Var = this.a;
        if (zl5Var == null) {
            tm6Var = null;
        } else {
            tm6Var = ((q25) zl5Var).a;
        }
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            ypd.b(R, tm6Var);
            Parcel Q = hfeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void j(int i) {
        wn4 wn4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                wn4Var.c0(4);
                return;
            }
            wn4Var.c0(2);
            return;
        }
        wn4Var.c0(1);
    }

    public final void k(boolean z) {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            int i = ypd.a;
            R.writeInt(z ? 1 : 0);
            hfeVar.V(R, 22);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void l(em5 em5Var) {
        wn4 wn4Var = this.a;
        n25 n25Var = new n25(em5Var, (byte) 5);
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            zdd zddVar = new zdd(n25Var, 0);
            Parcel R = hfeVar.R();
            ypd.c(R, zddVar);
            hfeVar.V(R, 96);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void m(h22 h22Var) {
        wn4 wn4Var = this.a;
        n25 n25Var = new n25(this, h22Var);
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            zdd zddVar = new zdd(n25Var, (byte) 0);
            Parcel R = hfeVar.R();
            ypd.c(R, zddVar);
            hfeVar.V(R, 30);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        wn4 wn4Var = this.a;
        wn4Var.getClass();
        try {
            hfe hfeVar = (hfe) wn4Var.b;
            Parcel R = hfeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            hfeVar.V(R, 39);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }
}
