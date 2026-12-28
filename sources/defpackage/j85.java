package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class j85 {
    public jf4 a;
    public HashMap b;
    public HashMap c;

    public final i85 a(bf3 bf3Var) {
        t7g t7gVar;
        jf4 jf4Var = this.a;
        yr6 yr6Var = (yr6) bf3Var.b;
        jf4Var.getClass();
        xr6 xr6Var = null;
        try {
            dvh.i(yr6Var, "MarkerOptions must not be null.");
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.b(R, yr6Var);
            Parcel Q = e8hVar.Q(R, 11);
            IBinder readStrongBinder = Q.readStrongBinder();
            int i = yji.b;
            if (readStrongBinder == null) {
                t7gVar = 0;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
                if (queryLocalInterface instanceof t7g) {
                    t7gVar = (t7g) queryLocalInterface;
                } else {
                    t7gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", (byte) 6);
                }
            }
            Q.recycle();
            if (t7gVar != 0) {
                xr6Var = new xr6(t7gVar);
            }
            i85 i85Var = new i85(xr6Var);
            this.b.put(xr6Var, i85Var);
            return i85Var;
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public final void b(fq5 fq5Var) {
        jf4 jf4Var = this.a;
        u6g u6gVar = ((g85) fq5Var).a;
        jf4Var.getClass();
        try {
            dvh.i(u6gVar, "CameraUpdate must not be null.");
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.c(R, (nr5) u6gVar.a);
            e8hVar.V(R, 5);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void c(fq5 fq5Var) {
        jf4 jf4Var = this.a;
        u6g u6gVar = ((g85) fq5Var).a;
        jf4Var.getClass();
        try {
            dvh.i(u6gVar, "CameraUpdate must not be null.");
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.c(R, (nr5) u6gVar.a);
            R.writeInt(500);
            yig.c(R, null);
            e8hVar.V(R, 7);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final l25 d() {
        CameraPosition createFromParcel;
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel Q = e8hVar.Q(e8hVar.R(), 1);
            Parcelable.Creator<CameraPosition> creator = CameraPosition.CREATOR;
            int i = yig.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            CameraPosition cameraPosition = createFromParcel;
            Q.recycle();
            LatLng latLng = cameraPosition.a;
            return new l25(new nq5(latLng.a, latLng.b), cameraPosition.b);
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public final float e() {
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel Q = e8hVar.Q(e8hVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i1g.i(e);
            return 0.0f;
        }
    }

    public final float f() {
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel Q = e8hVar.Q(e8hVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            i1g.i(e);
            return 0.0f;
        }
    }

    public final yd3 g() {
        Object o1gVar;
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            afe afeVar = (afe) jf4Var.c;
            if (afeVar == null) {
                e8h e8hVar = (e8h) jf4Var.b;
                Parcel Q = e8hVar.Q(e8hVar.R(), 25);
                IBinder readStrongBinder = Q.readStrongBinder();
                if (readStrongBinder == null) {
                    o1gVar = null;
                } else {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    if (queryLocalInterface instanceof nig) {
                        o1gVar = (nig) queryLocalInterface;
                    } else {
                        o1gVar = new o1g(readStrongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", (byte) 6);
                    }
                }
                Q.recycle();
                afeVar = new afe(o1gVar, (byte) 4);
                jf4Var.c = afeVar;
            }
            yd3 yd3Var = new yd3((byte) 14);
            yd3Var.b = afeVar;
            return yd3Var;
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public final void h(fq5 fq5Var) {
        jf4 jf4Var = this.a;
        u6g u6gVar = ((g85) fq5Var).a;
        jf4Var.getClass();
        try {
            dvh.i(u6gVar, "CameraUpdate must not be null.");
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.c(R, (nr5) u6gVar.a);
            e8hVar.V(R, 4);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void i(jq5 jq5Var) {
        fr6 fr6Var;
        jf4 jf4Var = this.a;
        if (jq5Var == null) {
            fr6Var = null;
        } else {
            fr6Var = ((k85) jq5Var).a;
        }
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            yig.b(R, fr6Var);
            Parcel Q = e8hVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void j(int i) {
        jf4 jf4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                jf4Var.U(4);
                return;
            }
            jf4Var.U(2);
            return;
        }
        jf4Var.U(1);
    }

    public final void k(boolean z) {
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            int i = yig.a;
            R.writeInt(z ? 1 : 0);
            e8hVar.V(R, 22);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void l(oq5 oq5Var) {
        jf4 jf4Var = this.a;
        s15 s15Var = new s15(oq5Var, (byte) 10);
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            d7g d7gVar = new d7g(s15Var, 0);
            Parcel R = e8hVar.R();
            yig.c(R, d7gVar);
            e8hVar.V(R, 96);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void m(zx1 zx1Var) {
        jf4 jf4Var = this.a;
        s15 s15Var = new s15(this, zx1Var);
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            d7g d7gVar = new d7g(s15Var);
            Parcel R = e8hVar.R();
            yig.c(R, d7gVar);
            e8hVar.V(R, 30);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        jf4 jf4Var = this.a;
        jf4Var.getClass();
        try {
            e8h e8hVar = (e8h) jf4Var.b;
            Parcel R = e8hVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            e8hVar.V(R, 39);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }
}
