package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class u15 {
    public rn4 a;
    public HashMap b;
    public HashMap c;

    public final t15 a(ui4 ui4Var) {
        ycd ycdVar;
        rn4 rn4Var = this.a;
        jm6 jm6Var = (jm6) ui4Var.b;
        rn4Var.getClass();
        im6 im6Var = null;
        try {
            vye.i(jm6Var, "MarkerOptions must not be null.");
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.b(R, jm6Var);
            Parcel Q = ndeVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = lpf.b;
            if (readStrongBinder == null) {
                ycdVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof ycd) {
                    ycdVar = (ycd) queryLocalInterface;
                } else {
                    ycdVar = new s6d(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (ycdVar != 0) {
                im6Var = new im6(ycdVar);
            }
            t15 t15Var = new t15(im6Var);
            this.b.put(im6Var, t15Var);
            return t15Var;
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public final void b(rk5 rk5Var) {
        rn4 rn4Var = this.a;
        t05 t05Var = ((r15) rk5Var).a;
        rn4Var.getClass();
        try {
            vye.i(t05Var, "CameraUpdate must not be null.");
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.c(R, (zl5) t05Var.a);
            ndeVar.V(R, 5);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void c(rk5 rk5Var) {
        rn4 rn4Var = this.a;
        t05 t05Var = ((r15) rk5Var).a;
        rn4Var.getClass();
        try {
            vye.i(t05Var, "CameraUpdate must not be null.");
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.c(R, (zl5) t05Var.a);
            R.writeInt(500);
            god.c(R, null);
            ndeVar.V(R, 7);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final lz5 d() {
        CameraPosition createFromParcel;
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel Q = ndeVar.Q(ndeVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = god.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new lz5(new zk5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public final float e() {
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel Q = ndeVar.Q(ndeVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            m6d.i(e);
            return 0.0f;
        }
    }

    public final float f() {
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel Q = ndeVar.Q(ndeVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            m6d.i(e);
            return 0.0f;
        }
    }

    public final jj3 g() {
        Object s6dVar;
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            r29 r29Var = (r29) rn4Var.c;
            if (r29Var == null) {
                nde ndeVar = (nde) rn4Var.b;
                Parcel Q = ndeVar.Q(ndeVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    s6dVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof vnd) {
                        s6dVar = (vnd) queryLocalInterface;
                    } else {
                        s6dVar = new s6d(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                r29Var = new r29(s6dVar, (byte) 21);
                rn4Var.c = r29Var;
            }
            jj3 jj3Var = new jj3((byte) 10, false);
            jj3Var.b = r29Var;
            return jj3Var;
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public final void h(rk5 rk5Var) {
        rn4 rn4Var = this.a;
        t05 t05Var = ((r15) rk5Var).a;
        rn4Var.getClass();
        try {
            vye.i(t05Var, "CameraUpdate must not be null.");
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.c(R, (zl5) t05Var.a);
            ndeVar.V(R, 4);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void i(vk5 vk5Var) {
        pl6 pl6Var;
        rn4 rn4Var = this.a;
        if (vk5Var == null) {
            pl6Var = null;
        } else {
            pl6Var = ((v15) vk5Var).a;
        }
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            god.b(R, pl6Var);
            Parcel Q = ndeVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void j(int i) {
        rn4 rn4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                rn4Var.c0(4);
                return;
            }
            rn4Var.c0(2);
            return;
        }
        rn4Var.c0(1);
    }

    public final void k(boolean z) {
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            int i = god.a;
            R.writeInt(z ? 1 : 0);
            ndeVar.V(R, 22);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void l(al5 al5Var) {
        rn4 rn4Var = this.a;
        b15 b15Var = new b15(al5Var, (byte) 6);
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            hcd hcdVar = new hcd(b15Var, 0);
            Parcel R = ndeVar.R();
            god.c(R, hcdVar);
            ndeVar.V(R, 96);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void m(h22 h22Var) {
        rn4 rn4Var = this.a;
        b15 b15Var = new b15(this, h22Var);
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            hcd hcdVar = new hcd(b15Var);
            Parcel R = ndeVar.R();
            god.c(R, hcdVar);
            ndeVar.V(R, 30);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        rn4 rn4Var = this.a;
        rn4Var.getClass();
        try {
            nde ndeVar = (nde) rn4Var.b;
            Parcel R = ndeVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            ndeVar.V(R, 39);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }
}
