package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class tzd extends scd implements oof {
    public static final int c = 0;
    public final ny b;

    public tzd(ny nyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = nyVar;
    }

    public final void T() {
        this.b.j().a(new ykd(this, (byte) 3));
    }

    public final void U(sd6 sd6Var) {
        ny nyVar = this.b;
        synchronized (nyVar) {
            sd6 sd6Var2 = (sd6) nyVar.c;
            if (sd6Var2 != sd6Var) {
                sd6Var2.b = null;
                nyVar.c = sd6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        ny nyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) hud.a(parcel, LocationAvailability.CREATOR);
            hud.b(parcel);
            nyVar.j().a(new vjd((byte) 1));
            return true;
        }
        hud.b(parcel);
        nyVar.j().a(new uj9((LocationResult) hud.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
