package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class sc5 {
    public ct4 a;
    public HashMap b;
    public HashMap c;

    public final rc5 a(oo4 oo4Var) {
        gyd gydVar;
        ct4 ct4Var = this.a;
        dz6 dz6Var = (dz6) oo4Var.b;
        ct4Var.getClass();
        cz6 cz6Var = null;
        try {
            zkf.i(dz6Var, "MarkerOptions must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, dz6Var);
            Parcel Q = qyeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = kag.b;
            if (readStrongBinder == null) {
                gydVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof gyd) {
                    gydVar = (gyd) queryLocalInterface;
                } else {
                    gydVar = new yrd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (gydVar != 0) {
                cz6Var = new cz6(gydVar);
            }
            rc5 rc5Var = new rc5(cz6Var);
            this.b.put(cz6Var, rc5Var);
            return rc5Var;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void b(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            qyeVar.V(R, 5);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void c(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            R.writeInt(500);
            j9e.c(R, null);
            qyeVar.V(R, 7);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final s65 d() {
        CameraPosition createFromParcel;
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = j9e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            lw5 lw5Var = new lw5(latLng.a, latLng.b);
            float f = cameraPosition.b;
            ?? obj = new Object();
            obj.b = lw5Var;
            obj.a = f;
            return obj;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final float e() {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            uod.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel Q = qyeVar.Q(qyeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            uod.k(e);
            return 0.0f;
        }
    }

    public final ei3 g() {
        Object yrdVar;
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            dw8 dw8Var = (dw8) ct4Var.c;
            if (dw8Var == null) {
                qye qyeVar = (qye) ct4Var.b;
                Parcel Q = qyeVar.Q(qyeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    yrdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof y8e) {
                        yrdVar = (y8e) queryLocalInterface;
                    } else {
                        yrdVar = new yrd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                dw8Var = new dw8(yrdVar, (byte) 28);
                ct4Var.c = dw8Var;
            }
            ?? obj = new Object();
            obj.a = dw8Var;
            return obj;
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void h(dw5 dw5Var) {
        ct4 ct4Var = this.a;
        pm0 pm0Var = ((pc5) dw5Var).a;
        ct4Var.getClass();
        try {
            zkf.i(pm0Var, "CameraUpdate must not be null.");
            qye qyeVar = (qye) ct4Var.b;
            lx5 lx5Var = pm0Var.a;
            Parcel R = qyeVar.R();
            j9e.c(R, lx5Var);
            qyeVar.V(R, 4);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void i(hw5 hw5Var) {
        ky6 ky6Var;
        ct4 ct4Var = this.a;
        if (hw5Var == null) {
            ky6Var = null;
        } else {
            ky6Var = ((tc5) hw5Var).a;
        }
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            j9e.b(R, ky6Var);
            Parcel Q = qyeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void j(int i) {
        ct4 ct4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                ct4Var.l0(4);
                return;
            }
            ct4Var.l0(2);
            return;
        }
        ct4Var.l0(1);
    }

    public final void k(boolean z) {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            int i = j9e.a;
            R.writeInt(z ? 1 : 0);
            qyeVar.V(R, 22);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void l(mw5 mw5Var) {
        ct4 ct4Var = this.a;
        g75 g75Var = new g75(mw5Var, (byte) 9);
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            qxd qxdVar = new qxd(g75Var, 0);
            Parcel R = qyeVar.R();
            j9e.c(R, qxdVar);
            qyeVar.V(R, 96);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void m(b02 b02Var) {
        ct4 ct4Var = this.a;
        g75 g75Var = new g75(this, b02Var);
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            qxd qxdVar = new qxd(g75Var);
            Parcel R = qyeVar.R();
            j9e.c(R, qxdVar);
            qyeVar.V(R, 30);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        ct4 ct4Var = this.a;
        ct4Var.getClass();
        try {
            qye qyeVar = (qye) ct4Var.b;
            Parcel R = qyeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            qyeVar.V(R, 39);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }
}
