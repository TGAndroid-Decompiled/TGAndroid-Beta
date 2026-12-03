package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class i45 {
    public up4 a;
    public HashMap b;
    public HashMap c;

    public final h45 a(gj4 gj4Var) {
        sgd sgdVar;
        up4 up4Var = this.a;
        ep6 ep6Var = (ep6) gj4Var.b;
        up4Var.getClass();
        dp6 dp6Var = null;
        try {
            u2f.i(ep6Var, "MarkerOptions must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, ep6Var);
            Parcel Q = iheVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = ftf.b;
            if (readStrongBinder == null) {
                sgdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof sgd) {
                    sgdVar = (sgd) queryLocalInterface;
                } else {
                    sgdVar = new mad(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (sgdVar != 0) {
                dp6Var = new dp6(sgdVar);
            }
            h45 h45Var = new h45(dp6Var);
            this.b.put(dp6Var, h45Var);
            return h45Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (wo5) vu2Var.a);
            iheVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (wo5) vu2Var.a);
            R.writeInt(500);
            bsd.c(R, null);
            iheVar.V(R, 7);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final h26 d() {
        CameraPosition createFromParcel;
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = bsd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new h26(new wn5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final float e() {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final ap3 g() {
        Object madVar;
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            gw8 gw8Var = (gw8) up4Var.c;
            if (gw8Var == null) {
                ihe iheVar = (ihe) up4Var.b;
                Parcel Q = iheVar.Q(iheVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    madVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof qrd) {
                        madVar = (qrd) queryLocalInterface;
                    } else {
                        madVar = new mad(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                gw8Var = new gw8(madVar, (byte) 21);
                up4Var.c = gw8Var;
            }
            ap3 ap3Var = new ap3((byte) 8, false);
            ap3Var.b = gw8Var;
            return ap3Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void h(on5 on5Var) {
        up4 up4Var = this.a;
        vu2 vu2Var = ((f45) on5Var).a;
        up4Var.getClass();
        try {
            u2f.i(vu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (wo5) vu2Var.a);
            iheVar.V(R, 4);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void i(sn5 sn5Var) {
        lo6 lo6Var;
        up4 up4Var = this.a;
        if (sn5Var == null) {
            lo6Var = null;
        } else {
            lo6Var = ((j45) sn5Var).a;
        }
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, lo6Var);
            Parcel Q = iheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void j(int i) {
        up4 up4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                up4Var.e0(4);
                return;
            }
            up4Var.e0(2);
            return;
        }
        up4Var.e0(1);
    }

    public final void k(boolean z) {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            int i = bsd.a;
            R.writeInt(z ? 1 : 0);
            iheVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void l(xn5 xn5Var) {
        up4 up4Var = this.a;
        p35 p35Var = new p35(xn5Var, (byte) 6);
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(p35Var, 0);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 96);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void m(l32 l32Var) {
        up4 up4Var = this.a;
        p35 p35Var = new p35(this, l32Var);
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            bgd bgdVar = new bgd(p35Var);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 30);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        up4 up4Var = this.a;
        up4Var.getClass();
        try {
            ihe iheVar = (ihe) up4Var.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            iheVar.V(R, 39);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
