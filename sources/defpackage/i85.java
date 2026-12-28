package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class i85 {
    public final xr6 a;

    public i85(xr6 xr6Var) {
        this.a = xr6Var;
    }

    public final nq5 a() {
        LatLng createFromParcel;
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel Q = rjiVar.Q(rjiVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = yig.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new nq5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            i1g.i(e);
            return null;
        }
    }

    public final void b(nq5 nq5Var) {
        LatLng latLng = new LatLng(nq5Var.a, nq5Var.b);
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel R = rjiVar.R();
            yig.b(R, latLng);
            rjiVar.V(R, 3);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }

    public final void c(float f) {
        xr6 xr6Var = this.a;
        xr6Var.getClass();
        try {
            rji rjiVar = (rji) xr6Var.a;
            Parcel R = rjiVar.R();
            R.writeFloat(f);
            rjiVar.V(R, 22);
        } catch (RemoteException e) {
            i1g.i(e);
        }
    }
}
