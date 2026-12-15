package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class p65 {
    public final tr6 a;

    public p65(tr6 tr6Var) {
        this.a = tr6Var;
    }

    public final hq5 a() {
        LatLng createFromParcel;
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel Q = xwfVar.Q(xwfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = zvd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new hq5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            oad.g(e);
            return null;
        }
    }

    public final void b(hq5 hq5Var) {
        LatLng latLng = new LatLng(hq5Var.a, hq5Var.b);
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel R = xwfVar.R();
            zvd.b(R, latLng);
            xwfVar.V(R, 3);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }

    public final void c(float f) {
        tr6 tr6Var = this.a;
        tr6Var.getClass();
        try {
            xwf xwfVar = (xwf) tr6Var.a;
            Parcel R = xwfVar.R();
            R.writeFloat(f);
            xwfVar.V(R, 22);
        } catch (RemoteException e) {
            oad.g(e);
        }
    }
}
