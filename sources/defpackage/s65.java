package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class s65 {
    public xt4 a;
    public HashMap b;
    public HashMap c;

    public final r65 a(xl4 xl4Var) {
        bld bldVar;
        xt4 xt4Var = this.a;
        wr6 wr6Var = (wr6) xl4Var.b;
        xt4Var.getClass();
        vr6 vr6Var = null;
        try {
            j7f.i(wr6Var, "MarkerOptions must not be null.");
            sle sleVar = (sle) xt4Var.b;
            Parcel R = sleVar.R();
            jwd.b(R, wr6Var);
            Parcel Q = sleVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = oxf.b;
            if (readStrongBinder == null) {
                bldVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof bld) {
                    bldVar = (bld) queryLocalInterface;
                } else {
                    bldVar = new ued(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (bldVar != 0) {
                vr6Var = new vr6(bldVar);
            }
            r65 r65Var = new r65(vr6Var);
            this.b.put(vr6Var, r65Var);
            return r65Var;
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }

    public final void b(bq5 bq5Var) {
        xt4 xt4Var = this.a;
        el0 el0Var = ((p65) bq5Var).a;
        xt4Var.getClass();
        try {
            j7f.i(el0Var, "CameraUpdate must not be null.");
            sle sleVar = (sle) xt4Var.b;
            jr5 jr5Var = el0Var.a;
            Parcel R = sleVar.R();
            jwd.c(R, jr5Var);
            sleVar.V(R, 5);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void c(bq5 bq5Var) {
        xt4 xt4Var = this.a;
        el0 el0Var = ((p65) bq5Var).a;
        xt4Var.getClass();
        try {
            j7f.i(el0Var, "CameraUpdate must not be null.");
            sle sleVar = (sle) xt4Var.b;
            jr5 jr5Var = el0Var.a;
            Parcel R = sleVar.R();
            jwd.c(R, jr5Var);
            R.writeInt(500);
            jwd.c(R, null);
            sleVar.V(R, 7);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final h15 d() {
        CameraPosition createFromParcel;
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel Q = sleVar.Q(sleVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = jwd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new h15(new jq5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }

    public final float e() {
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel Q = sleVar.Q(sleVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            xad.g(e);
            return 0.0f;
        }
    }

    public final float f() {
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel Q = sleVar.Q(sleVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            xad.g(e);
            return 0.0f;
        }
    }

    public final v64 g() {
        Object uedVar;
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            r89 r89Var = (r89) xt4Var.c;
            if (r89Var == null) {
                sle sleVar = (sle) xt4Var.b;
                Parcel Q = sleVar.Q(sleVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    uedVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof yvd) {
                        uedVar = (yvd) queryLocalInterface;
                    } else {
                        uedVar = new ued(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                r89Var = new r89(uedVar, (byte) 19);
                xt4Var.c = r89Var;
            }
            ?? obj = new Object();
            obj.a = r89Var;
            return obj;
        } catch (RemoteException e) {
            xad.g(e);
            return null;
        }
    }

    public final void h(bq5 bq5Var) {
        xt4 xt4Var = this.a;
        el0 el0Var = ((p65) bq5Var).a;
        xt4Var.getClass();
        try {
            j7f.i(el0Var, "CameraUpdate must not be null.");
            sle sleVar = (sle) xt4Var.b;
            jr5 jr5Var = el0Var.a;
            Parcel R = sleVar.R();
            jwd.c(R, jr5Var);
            sleVar.V(R, 4);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void i(fq5 fq5Var) {
        dr6 dr6Var;
        xt4 xt4Var = this.a;
        if (fq5Var == null) {
            dr6Var = null;
        } else {
            dr6Var = ((t65) fq5Var).a;
        }
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel R = sleVar.R();
            jwd.b(R, dr6Var);
            Parcel Q = sleVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void j(int i) {
        xt4 xt4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                xt4Var.j0(4);
                return;
            }
            xt4Var.j0(2);
            return;
        }
        xt4Var.j0(1);
    }

    public final void k(boolean z) {
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel R = sleVar.R();
            int i = jwd.a;
            R.writeInt(z ? 1 : 0);
            sleVar.V(R, 22);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void l(kq5 kq5Var) {
        xt4 xt4Var = this.a;
        z55 z55Var = new z55(kq5Var, (byte) 6);
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            kkd kkdVar = new kkd(z55Var, 0);
            Parcel R = sleVar.R();
            jwd.c(R, kkdVar);
            sleVar.V(R, 96);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void m(p32 p32Var) {
        xt4 xt4Var = this.a;
        z55 z55Var = new z55(this, p32Var);
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            kkd kkdVar = new kkd(z55Var);
            Parcel R = sleVar.R();
            jwd.c(R, kkdVar);
            sleVar.V(R, 30);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        xt4 xt4Var = this.a;
        xt4Var.getClass();
        try {
            sle sleVar = (sle) xt4Var.b;
            Parcel R = sleVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            sleVar.V(R, 39);
        } catch (RemoteException e) {
            xad.g(e);
        }
    }
}
