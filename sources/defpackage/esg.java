package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class esg extends h5g implements vgi {
    public static final int c = 0;
    public final cz b;

    public esg(cz czVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = czVar;
    }

    public final void T() {
        this.b.j().a(new q8b(this, (byte) 18));
    }

    public final void U(ze6 ze6Var) {
        cz czVar = this.b;
        synchronized (czVar) {
            ze6 ze6Var2 = (ze6) czVar.c;
            if (ze6Var2 != ze6Var) {
                ze6Var2.b = null;
                czVar.c = ze6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) rmg.a(parcel, LocationAvailability.CREATOR);
            rmg.b(parcel);
            czVar.j().a(new v1g((byte) 2));
            return true;
        }
        rmg.b(parcel);
        czVar.j().a(new whe((LocationResult) rmg.a(parcel, LocationResult.CREATOR), (byte) 13));
        return true;
    }
}
