package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class m35 {
    public zo4 a;
    public HashMap b;
    public HashMap c;

    public final l35 a(li4 li4Var) {
        ufd ufdVar;
        zo4 zo4Var = this.a;
        jo6 jo6Var = (jo6) li4Var.b;
        zo4Var.getClass();
        io6 io6Var = null;
        try {
            x1f.i(jo6Var, "MarkerOptions must not be null.");
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.b(R, jo6Var);
            Parcel Q = lgeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = gsf.b;
            if (readStrongBinder == null) {
                ufdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof ufd) {
                    ufdVar = (ufd) queryLocalInterface;
                } else {
                    ufdVar = new o9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (ufdVar != 0) {
                io6Var = new io6(ufdVar);
            }
            l35 l35Var = new l35(io6Var);
            this.b.put(io6Var, l35Var);
            return l35Var;
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }

    public final void b(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            x1f.i(l25Var, "CameraUpdate must not be null.");
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.c(R, (ao5) l25Var.a);
            lgeVar.V(R, 5);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void c(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            x1f.i(l25Var, "CameraUpdate must not be null.");
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.c(R, (ao5) l25Var.a);
            R.writeInt(500);
            crd.c(R, null);
            lgeVar.V(R, 7);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final l16 d() {
        CameraPosition createFromParcel;
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel Q = lgeVar.Q(lgeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = crd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new l16(new an5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }

    public final float e() {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel Q = lgeVar.Q(lgeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel Q = lgeVar.Q(lgeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            u5d.k(e);
            return 0.0f;
        }
    }

    public final eo3 g() {
        Object o9dVar;
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            bc9 bc9Var = (bc9) zo4Var.c;
            if (bc9Var == null) {
                lge lgeVar = (lge) zo4Var.b;
                Parcel Q = lgeVar.Q(lgeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    o9dVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof rqd) {
                        o9dVar = (rqd) queryLocalInterface;
                    } else {
                        o9dVar = new o9d(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                bc9Var = new bc9(o9dVar, (byte) 19);
                zo4Var.c = bc9Var;
            }
            eo3 eo3Var = new eo3((byte) 9, false);
            eo3Var.b = bc9Var;
            return eo3Var;
        } catch (RemoteException e) {
            u5d.k(e);
            return null;
        }
    }

    public final void h(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            x1f.i(l25Var, "CameraUpdate must not be null.");
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.c(R, (ao5) l25Var.a);
            lgeVar.V(R, 4);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void i(wm5 wm5Var) {
        qn6 qn6Var;
        zo4 zo4Var = this.a;
        if (wm5Var == null) {
            qn6Var = null;
        } else {
            qn6Var = ((n35) wm5Var).a;
        }
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            crd.b(R, qn6Var);
            Parcel Q = lgeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void j(int i) {
        zo4 zo4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                zo4Var.e0(4);
                return;
            }
            zo4Var.e0(2);
            return;
        }
        zo4Var.e0(1);
    }

    public final void k(boolean z) {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            int i = crd.a;
            R.writeInt(z ? 1 : 0);
            lgeVar.V(R, 22);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void l(bn5 bn5Var) {
        zo4 zo4Var = this.a;
        t25 t25Var = new t25(bn5Var, (byte) 6);
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            dfd dfdVar = new dfd(t25Var, 0);
            Parcel R = lgeVar.R();
            crd.c(R, dfdVar);
            lgeVar.V(R, 96);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void m(x22 x22Var) {
        zo4 zo4Var = this.a;
        t25 t25Var = new t25(this, x22Var);
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            dfd dfdVar = new dfd(t25Var);
            Parcel R = lgeVar.R();
            crd.c(R, dfdVar);
            lgeVar.V(R, 30);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            lge lgeVar = (lge) zo4Var.b;
            Parcel R = lgeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            lgeVar.V(R, 39);
        } catch (RemoteException e) {
            u5d.k(e);
        }
    }
}
