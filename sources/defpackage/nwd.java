package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class nwd extends m9d implements ilf {
    public static final int c = 0;
    public final px b;

    public nwd(px pxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = pxVar;
    }

    public final void T() {
        this.b.j().a(new nsd(this, (byte) 1));
    }

    public final void U(eb6 eb6Var) {
        px pxVar = this.b;
        synchronized (pxVar) {
            eb6 eb6Var2 = (eb6) pxVar.c;
            if (eb6Var2 != eb6Var) {
                eb6Var2.b = null;
                pxVar.c = eb6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        px pxVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) ard.a(parcel, LocationAvailability.CREATOR);
            ard.b(parcel);
            pxVar.j().a(new qgd((byte) 1));
            return true;
        }
        ard.b(parcel);
        pxVar.j().a(new yed((LocationResult) ard.a(parcel, LocationResult.CREATOR), (byte) 2));
        return true;
    }
}
