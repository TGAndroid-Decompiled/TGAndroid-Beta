package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class t65 {
    public yt4 a;
    public HashMap b;
    public HashMap c;

    public final s65 a(yl4 yl4Var) {
        dld dldVar;
        yt4 yt4Var = this.a;
        xr6 xr6Var = (xr6) yl4Var.b;
        yt4Var.getClass();
        wr6 wr6Var = null;
        try {
            l7f.i(xr6Var, "MarkerOptions must not be null.");
            ule uleVar = (ule) yt4Var.b;
            Parcel R = uleVar.R();
            lwd.b(R, xr6Var);
            Parcel Q = uleVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = qxf.b;
            if (readStrongBinder == null) {
                dldVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof dld) {
                    dldVar = (dld) queryLocalInterface;
                } else {
                    dldVar = new wed(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (dldVar != 0) {
                wr6Var = new wr6(dldVar);
            }
            s65 s65Var = new s65(wr6Var);
            this.b.put(wr6Var, s65Var);
            return s65Var;
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }

    public final void b(cq5 cq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((q65) cq5Var).a;
        yt4Var.getClass();
        try {
            l7f.i(el0Var, "CameraUpdate must not be null.");
            ule uleVar = (ule) yt4Var.b;
            kr5 kr5Var = el0Var.a;
            Parcel R = uleVar.R();
            lwd.c(R, kr5Var);
            uleVar.V(R, 5);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void c(cq5 cq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((q65) cq5Var).a;
        yt4Var.getClass();
        try {
            l7f.i(el0Var, "CameraUpdate must not be null.");
            ule uleVar = (ule) yt4Var.b;
            kr5 kr5Var = el0Var.a;
            Parcel R = uleVar.R();
            lwd.c(R, kr5Var);
            R.writeInt(500);
            lwd.c(R, null);
            uleVar.V(R, 7);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final i15 d() {
        CameraPosition createFromParcel;
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel Q = uleVar.Q(uleVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = lwd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new i15(new kq5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }

    public final float e() {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel Q = uleVar.Q(uleVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            zad.g(e);
            return 0.0f;
        }
    }

    public final float f() {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel Q = uleVar.Q(uleVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            zad.g(e);
            return 0.0f;
        }
    }

    public final w64 g() {
        Object wedVar;
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            s89 s89Var = (s89) yt4Var.c;
            if (s89Var == null) {
                ule uleVar = (ule) yt4Var.b;
                Parcel Q = uleVar.Q(uleVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    wedVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof awd) {
                        wedVar = (awd) queryLocalInterface;
                    } else {
                        wedVar = new wed(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                s89Var = new s89(wedVar, (byte) 19);
                yt4Var.c = s89Var;
            }
            ?? obj = new Object();
            obj.a = s89Var;
            return obj;
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }

    public final void h(cq5 cq5Var) {
        yt4 yt4Var = this.a;
        el0 el0Var = ((q65) cq5Var).a;
        yt4Var.getClass();
        try {
            l7f.i(el0Var, "CameraUpdate must not be null.");
            ule uleVar = (ule) yt4Var.b;
            kr5 kr5Var = el0Var.a;
            Parcel R = uleVar.R();
            lwd.c(R, kr5Var);
            uleVar.V(R, 4);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void i(gq5 gq5Var) {
        er6 er6Var;
        yt4 yt4Var = this.a;
        if (gq5Var == null) {
            er6Var = null;
        } else {
            er6Var = ((u65) gq5Var).a;
        }
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel R = uleVar.R();
            lwd.b(R, er6Var);
            Parcel Q = uleVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void j(int i) {
        yt4 yt4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                yt4Var.j0(4);
                return;
            }
            yt4Var.j0(2);
            return;
        }
        yt4Var.j0(1);
    }

    public final void k(boolean z) {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel R = uleVar.R();
            int i = lwd.a;
            R.writeInt(z ? 1 : 0);
            uleVar.V(R, 22);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void l(lq5 lq5Var) {
        yt4 yt4Var = this.a;
        a65 a65Var = new a65(lq5Var, (byte) 6);
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            mkd mkdVar = new mkd(a65Var, 0);
            Parcel R = uleVar.R();
            lwd.c(R, mkdVar);
            uleVar.V(R, 96);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void m(p32 p32Var) {
        yt4 yt4Var = this.a;
        a65 a65Var = new a65(this, p32Var);
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            mkd mkdVar = new mkd(a65Var);
            Parcel R = uleVar.R();
            lwd.c(R, mkdVar);
            uleVar.V(R, 30);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        yt4 yt4Var = this.a;
        yt4Var.getClass();
        try {
            ule uleVar = (ule) yt4Var.b;
            Parcel R = uleVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            uleVar.V(R, 39);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }
}
