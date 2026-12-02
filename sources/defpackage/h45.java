package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class h45 {
    public tp4 a;
    public HashMap b;
    public HashMap c;

    public final g45 a(gj4 gj4Var) {
        tgd tgdVar;
        tp4 tp4Var = this.a;
        dp6 dp6Var = (dp6) gj4Var.b;
        tp4Var.getClass();
        cp6 cp6Var = null;
        try {
            v2f.i(dp6Var, "MarkerOptions must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, dp6Var);
            Parcel Q = jheVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = gtf.b;
            if (readStrongBinder == null) {
                tgdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof tgd) {
                    tgdVar = (tgd) queryLocalInterface;
                } else {
                    tgdVar = new nad(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (tgdVar != 0) {
                cp6Var = new cp6(tgdVar);
            }
            g45 g45Var = new g45(cp6Var);
            this.b.put(cp6Var, g45Var);
            return g45Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.c(R, (vo5) uu2Var.a);
            jheVar.V(R, 5);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.c(R, (vo5) uu2Var.a);
            R.writeInt(500);
            csd.c(R, null);
            jheVar.V(R, 7);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final g26 d() {
        CameraPosition createFromParcel;
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = csd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new g26(new vn5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final float e() {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel Q = jheVar.Q(jheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            h7d.k(e);
            return 0.0f;
        }
    }

    public final zo3 g() {
        Object nadVar;
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            gw8 gw8Var = (gw8) tp4Var.c;
            if (gw8Var == null) {
                jhe jheVar = (jhe) tp4Var.b;
                Parcel Q = jheVar.Q(jheVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    nadVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof rrd) {
                        nadVar = (rrd) queryLocalInterface;
                    } else {
                        nadVar = new nad(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                gw8Var = new gw8(nadVar, (byte) 21);
                tp4Var.c = gw8Var;
            }
            zo3 zo3Var = new zo3((byte) 8, false);
            zo3Var.b = gw8Var;
            return zo3Var;
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void h(nn5 nn5Var) {
        tp4 tp4Var = this.a;
        uu2 uu2Var = ((e45) nn5Var).a;
        tp4Var.getClass();
        try {
            v2f.i(uu2Var, "CameraUpdate must not be null.");
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.c(R, (vo5) uu2Var.a);
            jheVar.V(R, 4);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void i(rn5 rn5Var) {
        ko6 ko6Var;
        tp4 tp4Var = this.a;
        if (rn5Var == null) {
            ko6Var = null;
        } else {
            ko6Var = ((i45) rn5Var).a;
        }
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            csd.b(R, ko6Var);
            Parcel Q = jheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void j(int i) {
        tp4 tp4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                tp4Var.e0(4);
                return;
            }
            tp4Var.e0(2);
            return;
        }
        tp4Var.e0(1);
    }

    public final void k(boolean z) {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            int i = csd.a;
            R.writeInt(z ? 1 : 0);
            jheVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void l(wn5 wn5Var) {
        tp4 tp4Var = this.a;
        o35 o35Var = new o35(wn5Var, (byte) 6);
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            cgd cgdVar = new cgd(o35Var, 0);
            Parcel R = jheVar.R();
            csd.c(R, cgdVar);
            jheVar.V(R, 96);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void m(k32 k32Var) {
        tp4 tp4Var = this.a;
        o35 o35Var = new o35(this, k32Var);
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            cgd cgdVar = new cgd(o35Var);
            Parcel R = jheVar.R();
            csd.c(R, cgdVar);
            jheVar.V(R, 30);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        tp4 tp4Var = this.a;
        tp4Var.getClass();
        try {
            jhe jheVar = (jhe) tp4Var.b;
            Parcel R = jheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            jheVar.V(R, 39);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
