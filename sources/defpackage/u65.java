package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class u65 {
    public final yr6 a;

    public u65(yr6 yr6Var) {
        this.a = yr6Var;
    }

    public final mq5 a() {
        LatLng createFromParcel;
        yr6 yr6Var = this.a;
        yr6Var.getClass();
        try {
            lxf lxfVar = (lxf) yr6Var.a;
            Parcel Q = lxfVar.Q(lxfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = nwd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new mq5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            bbd.g(e);
            return null;
        }
    }

    public final void b(mq5 mq5Var) {
        LatLng latLng = new LatLng(mq5Var.a, mq5Var.b);
        yr6 yr6Var = this.a;
        yr6Var.getClass();
        try {
            lxf lxfVar = (lxf) yr6Var.a;
            Parcel R = lxfVar.R();
            nwd.b(R, latLng);
            lxfVar.V(R, 3);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }

    public final void c(float f) {
        yr6 yr6Var = this.a;
        yr6Var.getClass();
        try {
            lxf lxfVar = (lxf) yr6Var.a;
            Parcel R = lxfVar.R();
            R.writeFloat(f);
            lxfVar.V(R, 22);
        } catch (RemoteException e) {
            bbd.g(e);
        }
    }
}
