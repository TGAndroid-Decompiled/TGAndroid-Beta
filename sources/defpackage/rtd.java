package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class rtd extends r6d implements oif {
    public static final int c = 0;
    public final qx b;

    public rtd(qx qxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = qxVar;
    }

    public final void T() {
        this.b.j().a(new t29(this, (byte) 28));
    }

    public final void U(d96 d96Var) {
        qx qxVar = this.b;
        synchronized (qxVar) {
            d96 d96Var2 = (d96) qxVar.c;
            if (d96Var2 != d96Var) {
                d96Var2.b = null;
                qxVar.c = d96Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        qx qxVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) fod.a(parcel, LocationAvailability.CREATOR);
            fod.b(parcel);
            qxVar.j().a(new vdd((byte) 1));
            return true;
        }
        fod.b(parcel);
        qxVar.j().a(new dcd((LocationResult) fod.a(parcel, LocationResult.CREATOR), (byte) 2));
        return true;
    }
}
