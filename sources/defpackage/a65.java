package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class a65 {
    public kt4 a;
    public HashMap b;
    public HashMap c;

    public final z55 a(so4 so4Var) {
        gjd gjdVar;
        kt4 kt4Var = this.a;
        br6 br6Var = (br6) so4Var.b;
        kt4Var.getClass();
        ar6 ar6Var = null;
        try {
            o5f.i(br6Var, "MarkerOptions must not be null.");
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            oud.b(R, br6Var);
            Parcel Q = wjeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = uvf.b;
            if (readStrongBinder == null) {
                gjdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof gjd) {
                    gjdVar = (gjd) queryLocalInterface;
                } else {
                    gjdVar = new add(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (gjdVar != 0) {
                ar6Var = new ar6(gjdVar);
            }
            z55 z55Var = new z55(ar6Var);
            this.b.put(ar6Var, z55Var);
            return z55Var;
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }

    public final void b(fp5 fp5Var) {
        kt4 kt4Var = this.a;
        dl0 dl0Var = ((x55) fp5Var).a;
        kt4Var.getClass();
        try {
            o5f.i(dl0Var, "CameraUpdate must not be null.");
            wje wjeVar = (wje) kt4Var.b;
            nq5 nq5Var = dl0Var.a;
            Parcel R = wjeVar.R();
            oud.c(R, nq5Var);
            wjeVar.V(R, 5);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void c(fp5 fp5Var) {
        kt4 kt4Var = this.a;
        dl0 dl0Var = ((x55) fp5Var).a;
        kt4Var.getClass();
        try {
            o5f.i(dl0Var, "CameraUpdate must not be null.");
            wje wjeVar = (wje) kt4Var.b;
            nq5 nq5Var = dl0Var.a;
            Parcel R = wjeVar.R();
            oud.c(R, nq5Var);
            R.writeInt(500);
            oud.c(R, null);
            wjeVar.V(R, 7);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final p05 d() {
        CameraPosition createFromParcel;
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel Q = wjeVar.Q(wjeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = oud.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new p05(new np5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }

    public final float e() {
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel Q = wjeVar.Q(wjeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            c9d.j(e);
            return 0.0f;
        }
    }

    public final float f() {
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel Q = wjeVar.Q(wjeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            c9d.j(e);
            return 0.0f;
        }
    }

    public final cv4 g() {
        Object addVar;
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wl8 wl8Var = (wl8) kt4Var.c;
            if (wl8Var == null) {
                wje wjeVar = (wje) kt4Var.b;
                Parcel Q = wjeVar.Q(wjeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    addVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof dud) {
                        addVar = (dud) queryLocalInterface;
                    } else {
                        addVar = new add(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                wl8Var = new wl8(addVar, (byte) 25);
                kt4Var.c = wl8Var;
            }
            ?? obj = new Object();
            obj.a = wl8Var;
            return obj;
        } catch (RemoteException e) {
            c9d.j(e);
            return null;
        }
    }

    public final void h(fp5 fp5Var) {
        kt4 kt4Var = this.a;
        dl0 dl0Var = ((x55) fp5Var).a;
        kt4Var.getClass();
        try {
            o5f.i(dl0Var, "CameraUpdate must not be null.");
            wje wjeVar = (wje) kt4Var.b;
            nq5 nq5Var = dl0Var.a;
            Parcel R = wjeVar.R();
            oud.c(R, nq5Var);
            wjeVar.V(R, 4);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void i(jp5 jp5Var) {
        iq6 iq6Var;
        kt4 kt4Var = this.a;
        if (jp5Var == null) {
            iq6Var = null;
        } else {
            iq6Var = ((b65) jp5Var).a;
        }
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            oud.b(R, iq6Var);
            Parcel Q = wjeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void j(int i) {
        kt4 kt4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                kt4Var.P(4);
                return;
            }
            kt4Var.P(2);
            return;
        }
        kt4Var.P(1);
    }

    public final void k(boolean z) {
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            int i = oud.a;
            R.writeInt(z ? 1 : 0);
            wjeVar.V(R, 22);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void l(op5 op5Var) {
        kt4 kt4Var = this.a;
        c35 c35Var = new c35(op5Var, (byte) 7);
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            pid pidVar = new pid(c35Var, 0);
            Parcel R = wjeVar.R();
            oud.c(R, pidVar);
            wjeVar.V(R, 96);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void m(t32 t32Var) {
        kt4 kt4Var = this.a;
        c35 c35Var = new c35(this, t32Var);
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            pid pidVar = new pid(c35Var);
            Parcel R = wjeVar.R();
            oud.c(R, pidVar);
            wjeVar.V(R, 30);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        kt4 kt4Var = this.a;
        kt4Var.getClass();
        try {
            wje wjeVar = (wje) kt4Var.b;
            Parcel R = wjeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            wjeVar.V(R, 39);
        } catch (RemoteException e) {
            c9d.j(e);
        }
    }
}
