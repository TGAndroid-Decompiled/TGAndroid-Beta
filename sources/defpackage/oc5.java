package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class oc5 {
    public final ny6 a;

    public oc5(ny6 ny6Var) {
        this.a = ny6Var;
    }

    public final hw5 a() {
        LatLng createFromParcel;
        ny6 ny6Var = this.a;
        ny6Var.getClass();
        try {
            u8g u8gVar = (u8g) ny6Var.a;
            Parcel Q = u8gVar.Q(u8gVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = a8e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new hw5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            pod.k(e);
            return null;
        }
    }

    public final void b(hw5 hw5Var) {
        LatLng latLng = new LatLng(hw5Var.a, hw5Var.b);
        ny6 ny6Var = this.a;
        ny6Var.getClass();
        try {
            u8g u8gVar = (u8g) ny6Var.a;
            Parcel R = u8gVar.R();
            a8e.b(R, latLng);
            u8gVar.V(R, 3);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }

    public final void c(float f) {
        ny6 ny6Var = this.a;
        ny6Var.getClass();
        try {
            u8g u8gVar = (u8g) ny6Var.a;
            Parcel R = u8gVar.R();
            R.writeFloat(f);
            u8gVar.V(R, 22);
        } catch (RemoteException e) {
            pod.k(e);
        }
    }
}
