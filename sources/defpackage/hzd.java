package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class hzd extends gcd implements dof {
    public static final int c = 0;
    public final jy b;

    public hzd(jy jyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = jyVar;
    }

    public final void T() {
        this.b.j().a(new he9(this, (byte) 28));
    }

    public final void U(oc6 oc6Var) {
        jy jyVar = this.b;
        synchronized (jyVar) {
            oc6 oc6Var2 = (oc6) jyVar.c;
            if (oc6Var2 != oc6Var) {
                oc6Var2.b = null;
                jyVar.c = oc6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        jy jyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) vtd.a(parcel, LocationAvailability.CREATOR);
            vtd.b(parcel);
            jyVar.j().a(new kjd((byte) 1));
            return true;
        }
        vtd.b(parcel);
        jyVar.j().a(new sg9((LocationResult) vtd.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
