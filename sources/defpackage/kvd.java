package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class kvd extends j8d implements gkf {
    public static final int c = 0;
    public final qx b;

    public kvd(qx qxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = qxVar;
    }

    public final void T() {
        this.b.j().a(new d39(this, (byte) 29));
    }

    public final void U(ga6 ga6Var) {
        qx qxVar = this.b;
        synchronized (qxVar) {
            ga6 ga6Var2 = (ga6) qxVar.c;
            if (ga6Var2 != ga6Var) {
                ga6Var2.b = null;
                qxVar.c = ga6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) xpd.a(parcel, LocationAvailability.CREATOR);
            xpd.b(parcel);
            qxVar.j().a(new nfd((byte) 1));
            return true;
        }
        xpd.b(parcel);
        qxVar.j().a(new vud((LocationResult) xpd.a(parcel, LocationResult.CREATOR), (byte) 0));
        return true;
    }
}
