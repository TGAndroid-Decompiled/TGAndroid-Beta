package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class ib5 {
    public final sx6 a;

    public ib5(sx6 sx6Var) {
        this.a = sx6Var;
    }

    public final ev5 a() {
        LatLng createFromParcel;
        sx6 sx6Var = this.a;
        sx6Var.getClass();
        try {
            r7g r7gVar = (r7g) sx6Var.a;
            Parcel Q = r7gVar.Q(r7gVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = u6e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new ev5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            hpd.i(e);
            return null;
        }
    }

    public final void b(ev5 ev5Var) {
        LatLng latLng = new LatLng(ev5Var.a, ev5Var.b);
        sx6 sx6Var = this.a;
        sx6Var.getClass();
        try {
            r7g r7gVar = (r7g) sx6Var.a;
            Parcel R = r7gVar.R();
            u6e.b(R, latLng);
            r7gVar.V(R, 3);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }

    public final void c(float f) {
        sx6 sx6Var = this.a;
        sx6Var.getClass();
        try {
            r7g r7gVar = (r7g) sx6Var.a;
            Parcel R = r7gVar.R();
            R.writeFloat(f);
            r7gVar.V(R, 22);
        } catch (RemoteException e) {
            hpd.i(e);
        }
    }
}
