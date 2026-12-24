package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.maps.model.LatLng;
public final class rc5 {
    public final cz6 a;

    public rc5(cz6 cz6Var) {
        this.a = cz6Var;
    }

    public final lw5 a() {
        LatLng createFromParcel;
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel Q = dagVar.Q(dagVar.R(), 4);
            Parcelable.Creator<LatLng> creator = LatLng.CREATOR;
            int i = j9e.a;
            if (Q.readInt() == 0) {
                createFromParcel = null;
            } else {
                createFromParcel = creator.createFromParcel(Q);
            }
            LatLng latLng = createFromParcel;
            Q.recycle();
            return new lw5(latLng.a, latLng.b);
        } catch (RemoteException e) {
            uod.k(e);
            return null;
        }
    }

    public final void b(lw5 lw5Var) {
        LatLng latLng = new LatLng(lw5Var.a, lw5Var.b);
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel R = dagVar.R();
            j9e.b(R, latLng);
            dagVar.V(R, 3);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }

    public final void c(float f) {
        cz6 cz6Var = this.a;
        cz6Var.getClass();
        try {
            dag dagVar = (dag) cz6Var.a;
            Parcel R = dagVar.R();
            R.writeFloat(f);
            dagVar.V(R, 22);
        } catch (RemoteException e) {
            uod.k(e);
        }
    }
}
