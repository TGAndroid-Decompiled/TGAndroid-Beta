package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class t15 {
    public final im6 a;

    public t15(im6 im6Var) {
        this.a = im6Var;
    }

    public final zk5 a() {
        LatLng createFromParcel;
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel Q = epfVar.Q(epfVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = god.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new zk5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            m6d.i(e);
            return null;
        }
    }

    public final void b(zk5 zk5Var) {
        LatLng latLng = new LatLng(zk5Var.a, zk5Var.b);
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel R = epfVar.R();
            god.b(R, latLng);
            epfVar.V(R, 3);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }

    public final void c(float f) {
        im6 im6Var = this.a;
        im6Var.getClass();
        try {
            epf epfVar = (epf) im6Var.a;
            Parcel R = epfVar.R();
            R.writeFloat(f);
            epfVar.V(R, 22);
        } catch (RemoteException e) {
            m6d.i(e);
        }
    }
}
