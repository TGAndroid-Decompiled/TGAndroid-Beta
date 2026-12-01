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
        qfd qfdVar;
        zo4 zo4Var = this.a;
        jo6 jo6Var = (jo6) li4Var.b;
        zo4Var.getClass();
        io6 io6Var = null;
        try {
            t1f.i(jo6Var, "MarkerOptions must not be null.");
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.b(R, jo6Var);
            Parcel Q = hgeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = csf.b;
            if (readStrongBinder == null) {
                qfdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof qfd) {
                    qfdVar = (qfd) queryLocalInterface;
                } else {
                    qfdVar = new k9d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (qfdVar != 0) {
                io6Var = new io6(qfdVar);
            }
            l35 l35Var = new l35(io6Var);
            this.b.put(io6Var, l35Var);
            return l35Var;
        } catch (RemoteException e) {
            p5d.k(e);
            return null;
        }
    }

    public final void b(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            t1f.i(l25Var, "CameraUpdate must not be null.");
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.c(R, (ao5) l25Var.a);
            hgeVar.V(R, 5);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void c(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            t1f.i(l25Var, "CameraUpdate must not be null.");
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.c(R, (ao5) l25Var.a);
            R.writeInt(500);
            yqd.c(R, null);
            hgeVar.V(R, 7);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final l16 d() {
        CameraPosition createFromParcel;
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            Parcel Q = hgeVar.Q(hgeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = yqd.a;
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
            p5d.k(e);
            return null;
        }
    }

    public final float e() {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            Parcel Q = hgeVar.Q(hgeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p5d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            Parcel Q = hgeVar.Q(hgeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            p5d.k(e);
            return 0.0f;
        }
    }

    public final eo3 g() {
        Object k9dVar;
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            xb9 xb9Var = (xb9) zo4Var.c;
            if (xb9Var == null) {
                hge hgeVar = (hge) zo4Var.b;
                Parcel Q = hgeVar.Q(hgeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    k9dVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof nqd) {
                        k9dVar = (nqd) queryLocalInterface;
                    } else {
                        k9dVar = new k9d(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                xb9Var = new xb9(k9dVar, (byte) 19);
                zo4Var.c = xb9Var;
            }
            eo3 eo3Var = new eo3((byte) 9, false);
            eo3Var.b = xb9Var;
            return eo3Var;
        } catch (RemoteException e) {
            p5d.k(e);
            return null;
        }
    }

    public final void h(sm5 sm5Var) {
        zo4 zo4Var = this.a;
        l25 l25Var = ((j35) sm5Var).a;
        zo4Var.getClass();
        try {
            t1f.i(l25Var, "CameraUpdate must not be null.");
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.c(R, (ao5) l25Var.a);
            hgeVar.V(R, 4);
        } catch (RemoteException e) {
            p5d.k(e);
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
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            yqd.b(R, qn6Var);
            Parcel Q = hgeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            p5d.k(e);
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
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            int i = yqd.a;
            R.writeInt(z ? 1 : 0);
            hgeVar.V(R, 22);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void l(bn5 bn5Var) {
        zo4 zo4Var = this.a;
        t25 t25Var = new t25(bn5Var, (byte) 6);
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            zed zedVar = new zed(t25Var, 0);
            Parcel R = hgeVar.R();
            yqd.c(R, zedVar);
            hgeVar.V(R, 96);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void m(x22 x22Var) {
        zo4 zo4Var = this.a;
        t25 t25Var = new t25(this, x22Var);
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            zed zedVar = new zed(t25Var);
            Parcel R = hgeVar.R();
            yqd.c(R, zedVar);
            hgeVar.V(R, 30);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        zo4 zo4Var = this.a;
        zo4Var.getClass();
        try {
            hge hgeVar = (hge) zo4Var.b;
            Parcel R = hgeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            hgeVar.V(R, 39);
        } catch (RemoteException e) {
            p5d.k(e);
        }
    }
}
