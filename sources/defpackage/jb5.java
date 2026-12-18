package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class jb5 {
    public lu4 a;
    public HashMap b;
    public HashMap c;

    public final ib5 a(kn4 kn4Var) {
        svd svdVar;
        lu4 lu4Var = this.a;
        tx6 tx6Var = (tx6) kn4Var.a;
        lu4Var.getClass();
        sx6 sx6Var = null;
        try {
            mif.i(tx6Var, "MarkerOptions must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, tx6Var);
            Parcel Q = cweVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = y7g.b;
            if (readStrongBinder == null) {
                svdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof svd) {
                    svdVar = (svd) queryLocalInterface;
                } else {
                    svdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (svdVar != 0) {
                sx6Var = new sx6(svdVar);
            }
            ib5 ib5Var = new ib5(sx6Var);
            this.b.put(sx6Var, ib5Var);
            return ib5Var;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final void b(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            cweVar.V(R, 5);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void c(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            R.writeInt(500);
            u6e.c(R, null);
            cweVar.V(R, 7);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final l55 d() {
        CameraPosition createFromParcel;
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = u6e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            ev5 ev5Var = new ev5(latLng.a, latLng.b);
            float f = cameraPosition.b;
            ?? obj = new Object();
            obj.b = ev5Var;
            obj.a = f;
            return obj;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final float e() {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0.0f;
        }
    }

    public final float f() {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel Q = cweVar.Q(cweVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            hpd.i(e);
            return 0.0f;
        }
    }

    public final ah3 g() {
        Object kpdVar;
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            it8 it8Var = (it8) lu4Var.c;
            if (it8Var == null) {
                cwe cweVar = (cwe) lu4Var.b;
                Parcel Q = cweVar.Q(cweVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    kpdVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof j6e) {
                        kpdVar = (j6e) queryLocalInterface;
                    } else {
                        kpdVar = new kpd(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                it8Var = new it8(kpdVar, (byte) 27);
                lu4Var.c = it8Var;
            }
            ?? obj = new Object();
            obj.a = it8Var;
            return obj;
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final void h(wu5 wu5Var) {
        lu4 lu4Var = this.a;
        pl0 pl0Var = ((gb5) wu5Var).a;
        lu4Var.getClass();
        try {
            mif.i(pl0Var, "CameraUpdate must not be null.");
            cwe cweVar = (cwe) lu4Var.b;
            ew5 ew5Var = pl0Var.a;
            Parcel R = cweVar.R();
            u6e.c(R, ew5Var);
            cweVar.V(R, 4);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void i(av5 av5Var) {
        ax6 ax6Var;
        lu4 lu4Var = this.a;
        if (av5Var == null) {
            ax6Var = null;
        } else {
            ax6Var = ((kb5) av5Var).a;
        }
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            u6e.b(R, ax6Var);
            Parcel Q = cweVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void j(int i) {
        lu4 lu4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                lu4Var.U(4);
                return;
            }
            lu4Var.U(2);
            return;
        }
        lu4Var.U(1);
    }

    public final void k(boolean z) {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            int i = u6e.a;
            R.writeInt(z ? 1 : 0);
            cweVar.V(R, 22);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void l(fv5 fv5Var) {
        lu4 lu4Var = this.a;
        qa5 qa5Var = new qa5(fv5Var, (byte) 6);
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            cvd cvdVar = new cvd(qa5Var, 0);
            Parcel R = cweVar.R();
            u6e.c(R, cvdVar);
            cweVar.V(R, 96);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void m(dz1 dz1Var) {
        lu4 lu4Var = this.a;
        qa5 qa5Var = new qa5(this, dz1Var);
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            cvd cvdVar = new cvd(qa5Var);
            Parcel R = cweVar.R();
            u6e.c(R, cvdVar);
            cweVar.V(R, 30);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        lu4 lu4Var = this.a;
        lu4Var.getClass();
        try {
            cwe cweVar = (cwe) lu4Var.b;
            Parcel R = cweVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            cweVar.V(R, 39);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }
}
