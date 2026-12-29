package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class k85 {
    public kf4 a;
    public HashMap b;
    public HashMap c;

    public final j85 a(cf3 cf3Var) {
        nbg nbgVar;
        kf4 kf4Var = this.a;
        ft6 ft6Var = (ft6) cf3Var.b;
        kf4Var.getClass();
        et6 et6Var = null;
        try {
            ryh.i(ft6Var, "MarkerOptions must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, ft6Var);
            Parcel Q = ybhVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = sni.b;
            if (readStrongBinder == null) {
                nbgVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof nbg) {
                    nbgVar = (nbg) queryLocalInterface;
                } else {
                    nbgVar = new i5g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (nbgVar != 0) {
                et6Var = new et6(nbgVar);
            }
            j85 j85Var = new j85(et6Var);
            this.b.put(et6Var, j85Var);
            return j85Var;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final void b(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.c(R, (pr5) oagVar.a);
            ybhVar.V(R, 5);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void c(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.c(R, (pr5) oagVar.a);
            R.writeInt(500);
            smg.c(R, null);
            ybhVar.V(R, 7);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final m25 d() {
        CameraPosition createFromParcel;
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = smg.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            pq5 pq5Var = new pq5(latLng.a, latLng.b);
            float f = cameraPosition.b;
            ?? obj = new Object();
            obj.b = pq5Var;
            obj.a = f;
            return obj;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final float e() {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel Q = ybhVar.Q(ybhVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i3g.k(e);
            return 0.0f;
        }
    }

    public final zd3 g() {
        Object i5gVar;
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            whe wheVar = (whe) kf4Var.c;
            if (wheVar == null) {
                ybh ybhVar = (ybh) kf4Var.b;
                Parcel Q = ybhVar.Q(ybhVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    i5gVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof hmg) {
                        i5gVar = (hmg) queryLocalInterface;
                    } else {
                        i5gVar = new i5g(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                wheVar = new whe(i5gVar, (byte) 4);
                kf4Var.c = wheVar;
            }
            zd3 zd3Var = new zd3((byte) 14);
            zd3Var.b = wheVar;
            return zd3Var;
        } catch (RemoteException e) {
            i3g.k(e);
            return null;
        }
    }

    public final void h(hq5 hq5Var) {
        kf4 kf4Var = this.a;
        oag oagVar = ((h85) hq5Var).a;
        kf4Var.getClass();
        try {
            ryh.i(oagVar, "CameraUpdate must not be null.");
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.c(R, (pr5) oagVar.a);
            ybhVar.V(R, 4);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void i(lq5 lq5Var) {
        ms6 ms6Var;
        kf4 kf4Var = this.a;
        if (lq5Var == null) {
            ms6Var = null;
        } else {
            ms6Var = ((l85) lq5Var).a;
        }
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            smg.b(R, ms6Var);
            Parcel Q = ybhVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void j(int i) {
        kf4 kf4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                kf4Var.U(4);
                return;
            }
            kf4Var.U(2);
            return;
        }
        kf4Var.U(1);
    }

    public final void k(boolean z) {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            int i = smg.a;
            R.writeInt(z ? 1 : 0);
            ybhVar.V(R, 22);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void l(qq5 qq5Var) {
        kf4 kf4Var = this.a;
        t15 t15Var = new t15(qq5Var, (byte) 10);
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(t15Var, 0);
            Parcel R = ybhVar.R();
            smg.c(R, xagVar);
            ybhVar.V(R, 96);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void m(ay1 ay1Var) {
        kf4 kf4Var = this.a;
        t15 t15Var = new t15(this, ay1Var);
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            xag xagVar = new xag(t15Var);
            Parcel R = ybhVar.R();
            smg.c(R, xagVar);
            ybhVar.V(R, 30);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        kf4 kf4Var = this.a;
        kf4Var.getClass();
        try {
            ybh ybhVar = (ybh) kf4Var.b;
            Parcel R = ybhVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            ybhVar.V(R, 39);
        } catch (RemoteException e) {
            i3g.k(e);
        }
    }
}
