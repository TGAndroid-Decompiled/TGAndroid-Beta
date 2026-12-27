package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class mc5 {
    public us4 a;
    public HashMap b;
    public HashMap c;

    public final lc5 a(hk3 hk3Var) {
        nhf nhfVar;
        us4 us4Var = this.a;
        wy6 wy6Var = (wy6) hk3Var.b;
        us4Var.getClass();
        vy6 vy6Var = null;
        try {
            g4h.i(wy6Var, "MarkerOptions must not be null.");
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            qsf.b(R, wy6Var);
            Parcel Q = whgVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = rth.b;
            if (readStrongBinder == null) {
                nhfVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof nhf) {
                    nhfVar = (nhf) queryLocalInterface;
                } else {
                    nhfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (nhfVar != 0) {
                vy6Var = new vy6(nhfVar);
            }
            lc5 lc5Var = new lc5(vy6Var);
            this.b.put(vy6Var, lc5Var);
            return lc5Var;
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public final void b(uv5 uv5Var) {
        us4 us4Var = this.a;
        mm0 mm0Var = ((ic5) uv5Var).a;
        us4Var.getClass();
        try {
            g4h.i(mm0Var, "CameraUpdate must not be null.");
            whg whgVar = (whg) us4Var.b;
            cx5 cx5Var = mm0Var.a;
            Parcel R = whgVar.R();
            qsf.c(R, cx5Var);
            whgVar.V(R, 5);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void c(uv5 uv5Var) {
        us4 us4Var = this.a;
        mm0 mm0Var = ((ic5) uv5Var).a;
        us4Var.getClass();
        try {
            g4h.i(mm0Var, "CameraUpdate must not be null.");
            whg whgVar = (whg) us4Var.b;
            cx5 cx5Var = mm0Var.a;
            Parcel R = whgVar.R();
            qsf.c(R, cx5Var);
            R.writeInt(500);
            qsf.c(R, null);
            whgVar.V(R, 7);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final m65 d() {
        CameraPosition createFromParcel;
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel Q = whgVar.Q(whgVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = qsf.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            cw5 cw5Var = new cw5(latLng.a, latLng.b);
            float f = cameraPosition.b;
            ?? obj = new Object();
            obj.b = cw5Var;
            obj.a = f;
            return obj;
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public final float e() {
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel Q = whgVar.Q(whgVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel Q = whgVar.Q(whgVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            yaf.j(e);
            return 0.0f;
        }
    }

    public final bl3 g() {
        Object ebfVar;
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            g9a g9aVar = (g9a) us4Var.c;
            if (g9aVar == null) {
                whg whgVar = (whg) us4Var.b;
                Parcel Q = whgVar.Q(whgVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    ebfVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof fsf) {
                        ebfVar = (fsf) queryLocalInterface;
                    } else {
                        ebfVar = new ebf(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                g9aVar = new g9a(ebfVar, (byte) 14);
                us4Var.c = g9aVar;
            }
            bl3 bl3Var = new bl3((byte) 10, false);
            bl3Var.b = g9aVar;
            return bl3Var;
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public final void h(uv5 uv5Var) {
        us4 us4Var = this.a;
        mm0 mm0Var = ((ic5) uv5Var).a;
        us4Var.getClass();
        try {
            g4h.i(mm0Var, "CameraUpdate must not be null.");
            whg whgVar = (whg) us4Var.b;
            cx5 cx5Var = mm0Var.a;
            Parcel R = whgVar.R();
            qsf.c(R, cx5Var);
            whgVar.V(R, 4);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void i(yv5 yv5Var) {
        dy6 dy6Var;
        us4 us4Var = this.a;
        if (yv5Var == null) {
            dy6Var = null;
        } else {
            dy6Var = ((nc5) yv5Var).a;
        }
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            qsf.b(R, dy6Var);
            Parcel Q = whgVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void j(int i) {
        us4 us4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                us4Var.a0(4);
                return;
            }
            us4Var.a0(2);
            return;
        }
        us4Var.a0(1);
    }

    public final void k(boolean z) {
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            int i = qsf.a;
            R.writeInt(z ? 1 : 0);
            whgVar.V(R, 22);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void l(dw5 dw5Var) {
        us4 us4Var = this.a;
        t55 t55Var = new t55(dw5Var, (byte) 10);
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            xgf xgfVar = new xgf(t55Var, 0);
            Parcel R = whgVar.R();
            qsf.c(R, xgfVar);
            whgVar.V(R, 96);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void m(uz1 uz1Var) {
        us4 us4Var = this.a;
        t55 t55Var = new t55(this, uz1Var);
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            xgf xgfVar = new xgf(t55Var);
            Parcel R = whgVar.R();
            qsf.c(R, xgfVar);
            whgVar.V(R, 30);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        us4 us4Var = this.a;
        us4Var.getClass();
        try {
            whg whgVar = (whg) us4Var.b;
            Parcel R = whgVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            whgVar.V(R, 39);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }
}
