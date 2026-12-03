package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class nxd extends lad implements imf {
    public static final int c = 0;
    public final dy b;

    public nxd(dy dyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = dyVar;
    }

    public final void T() {
        this.b.j().a(new u59(this, (byte) 28));
    }

    public final void U(xb6 xb6Var) {
        dy dyVar = this.b;
        synchronized (dyVar) {
            xb6 xb6Var2 = (xb6) dyVar.c;
            if (xb6Var2 != xb6Var) {
                xb6Var2.b = null;
                dyVar.c = xb6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        dy dyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) asd.a(parcel, LocationAvailability.CREATOR);
            asd.b(parcel);
            dyVar.j().a(new phd((byte) 1));
            return true;
        }
        asd.b(parcel);
        dyVar.j().a(new xc9((LocationResult) asd.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
