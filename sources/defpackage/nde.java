package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class nde extends oqd implements e2g {
    public static final int c = 0;
    public final tz b;

    public nde(tz tzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tzVar;
    }

    public final void T() {
        this.b.k().a(new awd(this, (byte) 4));
    }

    public final void U(el6 el6Var) {
        tz tzVar = this.b;
        synchronized (tzVar) {
            el6 el6Var2 = (el6) tzVar.c;
            if (el6Var2 != el6Var) {
                el6Var2.b = null;
                tzVar.c = el6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        tz tzVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) z7e.a(parcel, LocationAvailability.CREATOR);
            z7e.b(parcel);
            tzVar.k().a(new cnd((byte) 2));
            return true;
        }
        z7e.b(parcel);
        tzVar.k().a(new yce((LocationResult) z7e.a(parcel, LocationResult.CREATOR), (byte) 0));
        return true;
    }
}
