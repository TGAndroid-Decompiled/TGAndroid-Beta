package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class o25 {
    public final ln6 a;

    public o25(ln6 ln6Var) {
        this.a = ln6Var;
    }

    public final dm5 a() {
        LatLng createFromParcel;
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel Q = wqfVar.Q(wqfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = ypd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new dm5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            p4d.k(e);
            return null;
        }
    }

    public final void b(dm5 dm5Var) {
        LatLng latLng = new LatLng(dm5Var.a, dm5Var.b);
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel R = wqfVar.R();
            ypd.b(R, latLng);
            wqfVar.V(R, 3);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }

    public final void c(float f) {
        ln6 ln6Var = this.a;
        ln6Var.getClass();
        try {
            wqf wqfVar = (wqf) ln6Var.a;
            Parcel R = wqfVar.R();
            R.writeFloat(f);
            wqfVar.V(R, 22);
        } catch (RemoteException e) {
            p4d.k(e);
        }
    }
}
