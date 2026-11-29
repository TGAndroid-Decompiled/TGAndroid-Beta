package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class o25 {
    public final cn6 a;

    public o25(cn6 cn6Var) {
        this.a = cn6Var;
    }

    public final ul5 a() {
        LatLng createFromParcel;
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel Q = qpfVar.Q(qpfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = sod.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new ul5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            w3d.k(e);
            return null;
        }
    }

    public final void b(ul5 ul5Var) {
        LatLng latLng = new LatLng(ul5Var.a, ul5Var.b);
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel R = qpfVar.R();
            sod.b(R, latLng);
            qpfVar.V(R, 3);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }

    public final void c(float f) {
        cn6 cn6Var = this.a;
        cn6Var.getClass();
        try {
            qpf qpfVar = (qpf) cn6Var.a;
            Parcel R = qpfVar.R();
            R.writeFloat(f);
            qpfVar.V(R, 22);
        } catch (RemoteException e) {
            w3d.k(e);
        }
    }
}
