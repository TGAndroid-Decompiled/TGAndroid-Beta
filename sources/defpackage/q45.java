package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class q45 {
    public cq4 a;
    public HashMap b;
    public HashMap c;

    public final p45 a(qj4 qj4Var) {
        hid hidVar;
        cq4 cq4Var = this.a;
        op6 op6Var = (op6) qj4Var.b;
        cq4Var.getClass();
        np6 np6Var = null;
        try {
            n4f.i(op6Var, "MarkerOptions must not be null.");
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.b(R, op6Var);
            Parcel Q = yieVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = vuf.b;
            if (readStrongBinder == null) {
                hidVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof hid) {
                    hidVar = (hid) queryLocalInterface;
                } else {
                    hidVar = new bcd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (hidVar != 0) {
                np6Var = new np6(hidVar);
            }
            p45 p45Var = new p45(np6Var);
            this.b.put(np6Var, p45Var);
            return p45Var;
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }

    public final void b(vn5 vn5Var) {
        cq4 cq4Var = this.a;
        p35 p35Var = ((n45) vn5Var).a;
        cq4Var.getClass();
        try {
            n4f.i(p35Var, "CameraUpdate must not be null.");
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.c(R, (dp5) p35Var.a);
            yieVar.V(R, 5);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void c(vn5 vn5Var) {
        cq4 cq4Var = this.a;
        p35 p35Var = ((n45) vn5Var).a;
        cq4Var.getClass();
        try {
            n4f.i(p35Var, "CameraUpdate must not be null.");
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.c(R, (dp5) p35Var.a);
            R.writeInt(500);
            rtd.c(R, null);
            yieVar.V(R, 7);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final q26 d() {
        CameraPosition createFromParcel;
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel Q = yieVar.Q(yieVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = rtd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new q26(new do5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }

    public final float e() {
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel Q = yieVar.Q(yieVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel Q = yieVar.Q(yieVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            b8d.j(e);
            return 0.0f;
        }
    }

    public final ap3 g() {
        Object bcdVar;
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            e59 e59Var = (e59) cq4Var.c;
            if (e59Var == null) {
                yie yieVar = (yie) cq4Var.b;
                Parcel Q = yieVar.Q(yieVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    bcdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof gtd) {
                        bcdVar = (gtd) queryLocalInterface;
                    } else {
                        bcdVar = new bcd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                e59Var = new e59(bcdVar, (byte) 21);
                cq4Var.c = e59Var;
            }
            ?? obj = new Object();
            obj.a = e59Var;
            return obj;
        } catch (RemoteException e) {
            b8d.j(e);
            return null;
        }
    }

    public final void h(vn5 vn5Var) {
        cq4 cq4Var = this.a;
        p35 p35Var = ((n45) vn5Var).a;
        cq4Var.getClass();
        try {
            n4f.i(p35Var, "CameraUpdate must not be null.");
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.c(R, (dp5) p35Var.a);
            yieVar.V(R, 4);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void i(zn5 zn5Var) {
        vo6 vo6Var;
        cq4 cq4Var = this.a;
        if (zn5Var == null) {
            vo6Var = null;
        } else {
            vo6Var = ((r45) zn5Var).a;
        }
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            rtd.b(R, vo6Var);
            Parcel Q = yieVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void j(int i) {
        cq4 cq4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                cq4Var.e0(4);
                return;
            }
            cq4Var.e0(2);
            return;
        }
        cq4Var.e0(1);
    }

    public final void k(boolean z) {
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            int i = rtd.a;
            R.writeInt(z ? 1 : 0);
            yieVar.V(R, 22);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void l(eo5 eo5Var) {
        cq4 cq4Var = this.a;
        x35 x35Var = new x35(eo5Var, (byte) 6);
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            qhd qhdVar = new qhd(x35Var, 0);
            Parcel R = yieVar.R();
            rtd.c(R, qhdVar);
            yieVar.V(R, 96);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void m(k32 k32Var) {
        cq4 cq4Var = this.a;
        x35 x35Var = new x35(this, k32Var);
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            qhd qhdVar = new qhd(x35Var);
            Parcel R = yieVar.R();
            rtd.c(R, qhdVar);
            yieVar.V(R, 30);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        cq4 cq4Var = this.a;
        cq4Var.getClass();
        try {
            yie yieVar = (yie) cq4Var.b;
            Parcel R = yieVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            yieVar.V(R, 39);
        } catch (RemoteException e) {
            b8d.j(e);
        }
    }
}
