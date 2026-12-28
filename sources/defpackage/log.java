package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class log extends n1g implements bdi {
    public static final int c = 0;
    public final cz b;

    public log(cz czVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = czVar;
    }

    public final void T() {
        this.b.j().a(new x6b(this, (byte) 18));
    }

    public final void U(ve6 ve6Var) {
        cz czVar = this.b;
        synchronized (czVar) {
            ve6 ve6Var2 = (ve6) czVar.c;
            if (ve6Var2 != ve6Var) {
                ve6Var2.b = null;
                czVar.c = ve6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        cz czVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) xig.a(parcel, LocationAvailability.CREATOR);
            xig.b(parcel);
            czVar.j().a(new byf((byte) 2));
            return true;
        }
        xig.b(parcel);
        czVar.j().a(new afe((LocationResult) xig.a(parcel, LocationResult.CREATOR), (byte) 13));
        return true;
    }
}
