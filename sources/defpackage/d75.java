package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class d75 {
    public xq4 a;
    public HashMap b;
    public HashMap c;

    public final c75 a(gm3 gm3Var) {
        nod nodVar;
        xq4 xq4Var = this.a;
        bt6 bt6Var = (bt6) gm3Var.b;
        xq4Var.getClass();
        at6 at6Var = null;
        try {
            raf.i(bt6Var, "MarkerOptions must not be null.");
            epe epeVar = (epe) xq4Var.b;
            Parcel R = epeVar.R();
            xzd.b(R, bt6Var);
            Parcel Q = epeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = a1g.b;
            if (readStrongBinder == null) {
                nodVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof nod) {
                    nodVar = (nod) queryLocalInterface;
                } else {
                    nodVar = new iid(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (nodVar != 0) {
                at6Var = new at6(nodVar);
            }
            c75 c75Var = new c75(at6Var);
            this.b.put(at6Var, c75Var);
            return c75Var;
        } catch (RemoteException e) {
            hed.g(e);
            return null;
        }
    }

    public final void b(pq5 pq5Var) {
        xq4 xq4Var = this.a;
        dl0 dl0Var = ((a75) pq5Var).a;
        xq4Var.getClass();
        try {
            raf.i(dl0Var, "CameraUpdate must not be null.");
            epe epeVar = (epe) xq4Var.b;
            xr5 xr5Var = dl0Var.a;
            Parcel R = epeVar.R();
            xzd.c(R, xr5Var);
            epeVar.V(R, 5);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void c(pq5 pq5Var) {
        xq4 xq4Var = this.a;
        dl0 dl0Var = ((a75) pq5Var).a;
        xq4Var.getClass();
        try {
            raf.i(dl0Var, "CameraUpdate must not be null.");
            epe epeVar = (epe) xq4Var.b;
            xr5 xr5Var = dl0Var.a;
            Parcel R = epeVar.R();
            xzd.c(R, xr5Var);
            R.writeInt(500);
            xzd.c(R, null);
            epeVar.V(R, 7);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final r15 d() {
        CameraPosition createFromParcel;
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel Q = epeVar.Q(epeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = xzd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            xq5 xq5Var = new xq5(latLng.a, latLng.b);
            float f = cameraPosition.b;
            ?? obj = new Object();
            obj.b = xq5Var;
            obj.a = f;
            return obj;
        } catch (RemoteException e) {
            hed.g(e);
            return null;
        }
    }

    public final float e() {
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel Q = epeVar.Q(epeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hed.g(e);
            return 0.0f;
        }
    }

    public final float f() {
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel Q = epeVar.Q(epeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hed.g(e);
            return 0.0f;
        }
    }

    public final zd3 g() {
        Object iidVar;
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            k59 k59Var = (k59) xq4Var.c;
            if (k59Var == null) {
                epe epeVar = (epe) xq4Var.b;
                Parcel Q = epeVar.Q(epeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    iidVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof mzd) {
                        iidVar = (mzd) queryLocalInterface;
                    } else {
                        iidVar = new iid(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                k59Var = new k59(iidVar, (byte) 20);
                xq4Var.c = k59Var;
            }
            ?? obj = new Object();
            obj.a = k59Var;
            return obj;
        } catch (RemoteException e) {
            hed.g(e);
            return null;
        }
    }

    public final void h(pq5 pq5Var) {
        xq4 xq4Var = this.a;
        dl0 dl0Var = ((a75) pq5Var).a;
        xq4Var.getClass();
        try {
            raf.i(dl0Var, "CameraUpdate must not be null.");
            epe epeVar = (epe) xq4Var.b;
            xr5 xr5Var = dl0Var.a;
            Parcel R = epeVar.R();
            xzd.c(R, xr5Var);
            epeVar.V(R, 4);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void i(tq5 tq5Var) {
        is6 is6Var;
        xq4 xq4Var = this.a;
        if (tq5Var == null) {
            is6Var = null;
        } else {
            is6Var = ((e75) tq5Var).a;
        }
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel R = epeVar.R();
            xzd.b(R, is6Var);
            Parcel Q = epeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void j(int i) {
        xq4 xq4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                xq4Var.m0(4);
                return;
            }
            xq4Var.m0(2);
            return;
        }
        xq4Var.m0(1);
    }

    public final void k(boolean z) {
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel R = epeVar.R();
            int i = xzd.a;
            R.writeInt(z ? 1 : 0);
            epeVar.V(R, 22);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void l(yq5 yq5Var) {
        xq4 xq4Var = this.a;
        c45 c45Var = new c45(yq5Var, (byte) 7);
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            wnd wndVar = new wnd(c45Var, 0);
            Parcel R = epeVar.R();
            xzd.c(R, wndVar);
            epeVar.V(R, 96);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void m(i32 i32Var) {
        xq4 xq4Var = this.a;
        c45 c45Var = new c45(this, i32Var);
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            wnd wndVar = new wnd(c45Var);
            Parcel R = epeVar.R();
            xzd.c(R, wndVar);
            epeVar.V(R, 30);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        xq4 xq4Var = this.a;
        xq4Var.getClass();
        try {
            epe epeVar = (epe) xq4Var.b;
            Parcel R = epeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            epeVar.V(R, 39);
        } catch (RemoteException e) {
            hed.g(e);
        }
    }
}
