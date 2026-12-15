package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class s65 {
    public final wr6 a;

    public s65(wr6 wr6Var) {
        this.a = wr6Var;
    }

    public final kq5 a() {
        LatLng createFromParcel;
        wr6 wr6Var = this.a;
        wr6Var.getClass();
        try {
            jxf jxfVar = (jxf) wr6Var.a;
            Parcel Q = jxfVar.Q(jxfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = lwd.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new kq5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            zad.g(e);
            return null;
        }
    }

    public final void b(kq5 kq5Var) {
        LatLng latLng = new LatLng(kq5Var.a, kq5Var.b);
        wr6 wr6Var = this.a;
        wr6Var.getClass();
        try {
            jxf jxfVar = (jxf) wr6Var.a;
            Parcel R = jxfVar.R();
            lwd.b(R, latLng);
            jxfVar.V(R, 3);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }

    public final void c(float f) {
        wr6 wr6Var = this.a;
        wr6Var.getClass();
        try {
            jxf jxfVar = (jxf) wr6Var.a;
            Parcel R = jxfVar.R();
            R.writeFloat(f);
            jxfVar.V(R, 22);
        } catch (RemoteException e) {
            zad.g(e);
        }
    }
}
