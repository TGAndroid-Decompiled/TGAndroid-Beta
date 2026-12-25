package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class pc5 {
    public at4 a;
    public HashMap b;
    public HashMap c;

    public final oc5 a(mo4 mo4Var) {
        xwd xwdVar;
        at4 at4Var = this.a;
        oy6 oy6Var = (oy6) mo4Var.b;
        at4Var.getClass();
        ny6 ny6Var = null;
        try {
            rjf.i(oy6Var, "MarkerOptions must not be null.");
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            a8e.b(R, oy6Var);
            Parcel Q = hxeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = b9g.b;
            if (readStrongBinder == null) {
                xwdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof xwd) {
                    xwdVar = (xwd) queryLocalInterface;
                } else {
                    xwdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (xwdVar != 0) {
                ny6Var = new ny6(xwdVar);
            }
            oc5 oc5Var = new oc5(ny6Var);
            this.b.put(ny6Var, oc5Var);
            return oc5Var;
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }

    public final void b(zv5 zv5Var) {
        at4 at4Var = this.a;
        pm0 pm0Var = ((mc5) zv5Var).a;
        at4Var.getClass();
        try {
            rjf.i(pm0Var, "CameraUpdate must not be null.");
            hxe hxeVar = (hxe) at4Var.b;
            hx5 hx5Var = pm0Var.a;
            Parcel R = hxeVar.R();
            a8e.c(R, hx5Var);
            hxeVar.V(R, 5);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void c(zv5 zv5Var) {
        at4 at4Var = this.a;
        pm0 pm0Var = ((mc5) zv5Var).a;
        at4Var.getClass();
        try {
            rjf.i(pm0Var, "CameraUpdate must not be null.");
            hxe hxeVar = (hxe) at4Var.b;
            hx5 hx5Var = pm0Var.a;
            Parcel R = hxeVar.R();
            a8e.c(R, hx5Var);
            R.writeInt(500);
            a8e.c(R, null);
            hxeVar.V(R, 7);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final p65 d() {
        CameraPosition createFromParcel;
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel Q = hxeVar.Q(hxeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = a8e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new p65(new hw5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }

    public final float e() {
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel Q = hxeVar.Q(hxeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            pod.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel Q = hxeVar.Q(hxeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            pod.k(e);
            return 0.0f;
        }
    }

    public final ci3 g() {
        Object pqdVar;
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            dv8 dv8Var = (dv8) at4Var.c;
            if (dv8Var == null) {
                hxe hxeVar = (hxe) at4Var.b;
                Parcel Q = hxeVar.Q(hxeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    pqdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof p7e) {
                        pqdVar = (p7e) queryLocalInterface;
                    } else {
                        pqdVar = new pqd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                dv8Var = new dv8(pqdVar, (byte) 28);
                at4Var.c = dv8Var;
            }
            ?? obj = new Object();
            obj.a = dv8Var;
            return obj;
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }

    public final void h(zv5 zv5Var) {
        at4 at4Var = this.a;
        pm0 pm0Var = ((mc5) zv5Var).a;
        at4Var.getClass();
        try {
            rjf.i(pm0Var, "CameraUpdate must not be null.");
            hxe hxeVar = (hxe) at4Var.b;
            hx5 hx5Var = pm0Var.a;
            Parcel R = hxeVar.R();
            a8e.c(R, hx5Var);
            hxeVar.V(R, 4);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void i(dw5 dw5Var) {
        vx6 vx6Var;
        at4 at4Var = this.a;
        if (dw5Var == null) {
            vx6Var = null;
        } else {
            vx6Var = ((qc5) dw5Var).a;
        }
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            a8e.b(R, vx6Var);
            Parcel Q = hxeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void j(int i) {
        at4 at4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                at4Var.l0(4);
                return;
            }
            at4Var.l0(2);
            return;
        }
        at4Var.l0(1);
    }

    public final void k(boolean z) {
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            int i = a8e.a;
            R.writeInt(z ? 1 : 0);
            hxeVar.V(R, 22);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void l(iw5 iw5Var) {
        at4 at4Var = this.a;
        w55 w55Var = new w55(iw5Var, (byte) 10);
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            hwd hwdVar = new hwd(w55Var, 0);
            Parcel R = hxeVar.R();
            a8e.c(R, hwdVar);
            hxeVar.V(R, 96);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void m(zz1 zz1Var) {
        at4 at4Var = this.a;
        w55 w55Var = new w55(this, zz1Var);
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            hwd hwdVar = new hwd(w55Var);
            Parcel R = hxeVar.R();
            a8e.c(R, hwdVar);
            hxeVar.V(R, 30);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        at4 at4Var = this.a;
        at4Var.getClass();
        try {
            hxe hxeVar = (hxe) at4Var.b;
            Parcel R = hxeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            hxeVar.V(R, 39);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }
}
