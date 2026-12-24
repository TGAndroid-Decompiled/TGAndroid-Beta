package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class c75 {
    public final at6 a;

    public c75(at6 at6Var) {
        this.a = at6Var;
    }

    public final xq5 a() {
        LatLng createFromParcel;
        at6 at6Var = this.a;
        at6Var.getClass();
        try {
            t0g t0gVar = (t0g) at6Var.a;
            Parcel Q = t0gVar.Q(t0gVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = xzd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new xq5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            hed.f(e);
            return null;
        }
    }

    public final void b(xq5 xq5Var) {
        LatLng latLng = new LatLng(xq5Var.a, xq5Var.b);
        at6 at6Var = this.a;
        at6Var.getClass();
        try {
            t0g t0gVar = (t0g) at6Var.a;
            Parcel R = t0gVar.R();
            xzd.b(R, latLng);
            t0gVar.V(R, 3);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }

    public final void c(float f) {
        at6 at6Var = this.a;
        at6Var.getClass();
        try {
            t0g t0gVar = (t0g) at6Var.a;
            Parcel R = t0gVar.R();
            R.writeFloat(f);
            t0gVar.V(R, 22);
        } catch (RemoteException e) {
            hed.f(e);
        }
    }
}
