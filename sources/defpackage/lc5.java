package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class lc5 {
    public final vy6 a;

    public lc5(vy6 vy6Var) {
        this.a = vy6Var;
    }

    public final cw5 a() {
        LatLng createFromParcel;
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel Q = kthVar.Q(kthVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = qsf.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new cw5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            yaf.j(e);
            return null;
        }
    }

    public final void b(cw5 cw5Var) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel R = kthVar.R();
            qsf.b(R, latLng);
            kthVar.V(R, 3);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }

    public final void c(float f) {
        vy6 vy6Var = this.a;
        vy6Var.getClass();
        try {
            kth kthVar = (kth) vy6Var.a;
            Parcel R = kthVar.R();
            R.writeFloat(f);
            kthVar.V(R, 22);
        } catch (RemoteException e) {
            yaf.j(e);
        }
    }
}
