package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class v45 {
    public final tp6 a;

    public v45(tp6 tp6Var) {
        this.a = tp6Var;
    }

    public final jo5 a() {
        LatLng createFromParcel;
        tp6 tp6Var = this.a;
        tp6Var.getClass();
        try {
            uuf uufVar = (uuf) tp6Var.a;
            Parcel Q = uufVar.Q(uufVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = wtd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new jo5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            i8d.j(e);
            return null;
        }
    }

    public final void b(jo5 jo5Var) {
        LatLng latLng = new LatLng(jo5Var.a, jo5Var.b);
        tp6 tp6Var = this.a;
        tp6Var.getClass();
        try {
            uuf uufVar = (uuf) tp6Var.a;
            Parcel R = uufVar.R();
            wtd.b(R, latLng);
            uufVar.V(R, 3);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }

    public final void c(float f) {
        tp6 tp6Var = this.a;
        tp6Var.getClass();
        try {
            uuf uufVar = (uuf) tp6Var.a;
            Parcel R = uufVar.R();
            R.writeFloat(f);
            uufVar.V(R, 22);
        } catch (RemoteException e) {
            i8d.j(e);
        }
    }
}
