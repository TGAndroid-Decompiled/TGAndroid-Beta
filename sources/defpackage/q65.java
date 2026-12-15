package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class q65 {
    public vt4 a;
    public HashMap b;
    public HashMap c;

    public final p65 a(vl4 vl4Var) {
        skd skdVar;
        vt4 vt4Var = this.a;
        ur6 ur6Var = (ur6) vl4Var.b;
        vt4Var.getClass();
        tr6 tr6Var = null;
        try {
            z6f.i(ur6Var, "MarkerOptions must not be null.");
            ile ileVar = (ile) vt4Var.b;
            Parcel R = ileVar.R();
            zvd.b(R, ur6Var);
            Parcel Q = ileVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = exf.b;
            if (readStrongBinder == null) {
                skdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof skd) {
                    skdVar = (skd) queryLocalInterface;
                } else {
                    skdVar = new led(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (skdVar != 0) {
                tr6Var = new tr6(skdVar);
            }
            p65 p65Var = new p65(tr6Var);
            this.b.put(tr6Var, p65Var);
            return p65Var;
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public final void b(zp5 zp5Var) {
        vt4 vt4Var = this.a;
        el0 el0Var = ((n65) zp5Var).a;
        vt4Var.getClass();
        try {
            z6f.i(el0Var, "CameraUpdate must not be null.");
            ile ileVar = (ile) vt4Var.b;
            hr5 hr5Var = el0Var.a;
            Parcel R = ileVar.R();
            zvd.c(R, hr5Var);
            ileVar.V(R, 5);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void c(zp5 zp5Var) {
        vt4 vt4Var = this.a;
        el0 el0Var = ((n65) zp5Var).a;
        vt4Var.getClass();
        try {
            z6f.i(el0Var, "CameraUpdate must not be null.");
            ile ileVar = (ile) vt4Var.b;
            hr5 hr5Var = el0Var.a;
            Parcel R = ileVar.R();
            zvd.c(R, hr5Var);
            R.writeInt(500);
            zvd.c(R, null);
            ileVar.V(R, 7);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final f15 d() {
        CameraPosition createFromParcel;
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel Q = ileVar.Q(ileVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = zvd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new f15(new hq5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public final float e() {
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel Q = ileVar.Q(ileVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            oad.g(e);
            return 0.0f;
        }
    }

    public final float f() {
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel Q = ileVar.Q(ileVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            oad.g(e);
            return 0.0f;
        }
    }

    public final t64 g() {
        Object ledVar;
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            o89 o89Var = (o89) vt4Var.c;
            if (o89Var == null) {
                ile ileVar = (ile) vt4Var.b;
                Parcel Q = ileVar.Q(ileVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    ledVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof ovd) {
                        ledVar = (ovd) queryLocalInterface;
                    } else {
                        ledVar = new led(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                o89Var = new o89(ledVar, (byte) 19);
                vt4Var.c = o89Var;
            }
            ?? obj = new Object();
            obj.a = o89Var;
            return obj;
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public final void h(zp5 zp5Var) {
        vt4 vt4Var = this.a;
        el0 el0Var = ((n65) zp5Var).a;
        vt4Var.getClass();
        try {
            z6f.i(el0Var, "CameraUpdate must not be null.");
            ile ileVar = (ile) vt4Var.b;
            hr5 hr5Var = el0Var.a;
            Parcel R = ileVar.R();
            zvd.c(R, hr5Var);
            ileVar.V(R, 4);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void i(dq5 dq5Var) {
        br6 br6Var;
        vt4 vt4Var = this.a;
        if (dq5Var == null) {
            br6Var = null;
        } else {
            br6Var = ((r65) dq5Var).a;
        }
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel R = ileVar.R();
            zvd.b(R, br6Var);
            Parcel Q = ileVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void j(int i) {
        vt4 vt4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                vt4Var.j0(4);
                return;
            }
            vt4Var.j0(2);
            return;
        }
        vt4Var.j0(1);
    }

    public final void k(boolean z) {
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel R = ileVar.R();
            int i = zvd.a;
            R.writeInt(z ? 1 : 0);
            ileVar.V(R, 22);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void l(iq5 iq5Var) {
        vt4 vt4Var = this.a;
        x55 x55Var = new x55(iq5Var, (byte) 6);
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            bkd bkdVar = new bkd(x55Var, 0);
            Parcel R = ileVar.R();
            zvd.c(R, bkdVar);
            ileVar.V(R, 96);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void m(p32 p32Var) {
        vt4 vt4Var = this.a;
        x55 x55Var = new x55(this, p32Var);
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            bkd bkdVar = new bkd(x55Var);
            Parcel R = ileVar.R();
            zvd.c(R, bkdVar);
            ileVar.V(R, 30);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        vt4 vt4Var = this.a;
        vt4Var.getClass();
        try {
            ile ileVar = (ile) vt4Var.b;
            Parcel R = ileVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            ileVar.V(R, 39);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }
}
