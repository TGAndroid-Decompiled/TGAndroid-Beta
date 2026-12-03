package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import java.util.HashMap;
public final class g45 {
    public sp4 a;
    public HashMap b;
    public HashMap c;

    public final f45 a(fj4 fj4Var) {
        sgd sgdVar;
        sp4 sp4Var = this.a;
        cp6 cp6Var = (cp6) fj4Var.b;
        sp4Var.getClass();
        bp6 bp6Var = null;
        try {
            u2f.i(cp6Var, "MarkerOptions must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, cp6Var);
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
                bp6Var = new bp6(sgdVar);
            }
            f45 f45Var = new f45(bp6Var);
            this.b.put(bp6Var, f45Var);
            return f45Var;
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final void b(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (uo5) uu2Var.a);
            iheVar.V(R, 5);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void c(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (uo5) uu2Var.a);
            R.writeInt(500);
            bsd.c(R, null);
            iheVar.V(R, 7);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final f26 d() {
        CameraPosition createFromParcel;
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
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
            return new f26(new un5(latLng.a, latLng.b), cameraPosition.b, (byte) 2);
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final float e() {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 2);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0.0f;
        }
    }

    public final float f() {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel Q = iheVar.Q(iheVar.R(), 3);
            float readFloat = Q.readFloat();
            Q.recycle();
            return readFloat;
        } catch (RemoteException e) {
            g7d.k(e);
            return 0.0f;
        }
    }

    public final zo3 g() {
        Object madVar;
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            fw8 fw8Var = (fw8) sp4Var.c;
            if (fw8Var == null) {
                ihe iheVar = (ihe) sp4Var.b;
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
                fw8Var = new fw8(madVar, (byte) 21);
                sp4Var.c = fw8Var;
            }
            zo3 zo3Var = new zo3((byte) 8, false);
            zo3Var.b = fw8Var;
            return zo3Var;
        } catch (RemoteException e) {
            g7d.k(e);
            return null;
        }
    }

    public final void h(mn5 mn5Var) {
        sp4 sp4Var = this.a;
        uu2 uu2Var = ((d45) mn5Var).a;
        sp4Var.getClass();
        try {
            u2f.i(uu2Var, "CameraUpdate must not be null.");
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.c(R, (uo5) uu2Var.a);
            iheVar.V(R, 4);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void i(qn5 qn5Var) {
        jo6 jo6Var;
        sp4 sp4Var = this.a;
        if (qn5Var == null) {
            jo6Var = null;
        } else {
            jo6Var = ((h45) qn5Var).a;
        }
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            bsd.b(R, jo6Var);
            Parcel Q = iheVar.Q(R, 91);
            Q.readInt();
            Q.recycle();
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void j(int i) {
        sp4 sp4Var = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                sp4Var.e0(4);
                return;
            }
            sp4Var.e0(2);
            return;
        }
        sp4Var.e0(1);
    }

    public final void k(boolean z) {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            int i = bsd.a;
            R.writeInt(z ? 1 : 0);
            iheVar.V(R, 22);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void l(vn5 vn5Var) {
        sp4 sp4Var = this.a;
        n35 n35Var = new n35(vn5Var, (byte) 6);
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            bgd bgdVar = new bgd(n35Var, 0);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 96);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void m(k32 k32Var) {
        sp4 sp4Var = this.a;
        n35 n35Var = new n35(this, k32Var);
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            bgd bgdVar = new bgd(n35Var);
            Parcel R = iheVar.R();
            bsd.c(R, bgdVar);
            iheVar.V(R, 30);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }

    public final void n(int i, int i2, int i3, int i4) {
        sp4 sp4Var = this.a;
        sp4Var.getClass();
        try {
            ihe iheVar = (ihe) sp4Var.b;
            Parcel R = iheVar.R();
            R.writeInt(i);
            R.writeInt(i2);
            R.writeInt(i3);
            R.writeInt(i4);
            iheVar.V(R, 39);
        } catch (RemoteException e) {
            g7d.k(e);
        }
    }
}
