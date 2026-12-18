package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class fce extends jpd implements b1g {
    public static final int c = 0;
    public final ty b;

    public fce(ty tyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = tyVar;
    }

    public final void T() {
        this.b.k().a(new zzb(this, (byte) 14));
    }

    public final void U(xj6 xj6Var) {
        ty tyVar = this.b;
        synchronized (tyVar) {
            xj6 xj6Var2 = (xj6) tyVar.c;
            if (xj6Var2 != xj6Var) {
                xj6Var2.b = null;
                tyVar.c = xj6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        ty tyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) t6e.a(parcel, LocationAvailability.CREATOR);
            t6e.b(parcel);
            tyVar.k().a(new wld((byte) 2));
            return true;
        }
        t6e.b(parcel);
        tyVar.k().a(new d99((LocationResult) t6e.a(parcel, LocationResult.CREATOR), (byte) 27));
        return true;
    }
}
