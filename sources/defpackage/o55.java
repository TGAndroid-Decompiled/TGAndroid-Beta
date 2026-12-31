package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class o55 {
    public final jp6 a;

    public o55(jp6 jp6Var) {
        this.a = jp6Var;
    }

    public final jn5 a() {
        LatLng createFromParcel;
        jp6 jp6Var = this.a;
        jp6Var.getClass();
        try {
            wui wuiVar = (wui) jp6Var.a;
            Parcel Q = wuiVar.Q(wuiVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = hug.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new jn5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            scg.j(e);
            return null;
        }
    }

    public final void b(jn5 jn5Var) {
        LatLng latLng = new LatLng(jn5Var.a, jn5Var.b);
        jp6 jp6Var = this.a;
        jp6Var.getClass();
        try {
            wui wuiVar = (wui) jp6Var.a;
            Parcel R = wuiVar.R();
            hug.b(R, latLng);
            wuiVar.V(R, 3);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }

    public final void c(float f) {
        jp6 jp6Var = this.a;
        jp6Var.getClass();
        try {
            wui wuiVar = (wui) jp6Var.a;
            Parcel R = wuiVar.R();
            R.writeFloat(f);
            wuiVar.V(R, 22);
        } catch (RemoteException e) {
            scg.j(e);
        }
    }
}
