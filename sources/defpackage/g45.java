package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class g45 {
    public final cp6 a;

    public g45(cp6 cp6Var) {
        this.a = cp6Var;
    }

    public final vn5 a() {
        LatLng createFromParcel;
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel Q = zsfVar.Q(zsfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = csd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new vn5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            h7d.k(e);
            return null;
        }
    }

    public final void b(vn5 vn5Var) {
        LatLng latLng = new LatLng(vn5Var.a, vn5Var.b);
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel R = zsfVar.R();
            csd.b(R, latLng);
            zsfVar.V(R, 3);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }

    public final void c(float f) {
        cp6 cp6Var = this.a;
        cp6Var.getClass();
        try {
            zsf zsfVar = (zsf) cp6Var.a;
            Parcel R = zsfVar.R();
            R.writeFloat(f);
            zsfVar.V(R, 22);
        } catch (RemoteException e) {
            h7d.k(e);
        }
    }
}
