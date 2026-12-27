package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class cyf extends dbf implements tmh {
    public static final int c = 0;
    public final rz b;

    public cyf(rz rzVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = rzVar;
    }

    public final void T() {
        this.b.j().a(new tee(this, (byte) 10));
    }

    public final void U(al6 al6Var) {
        rz rzVar = this.b;
        synchronized (rzVar) {
            al6 al6Var2 = (al6) rzVar.c;
            if (al6Var2 != al6Var) {
                al6Var2.b = null;
                rzVar.c = al6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        rz rzVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) psf.a(parcel, LocationAvailability.CREATOR);
            psf.b(parcel);
            rzVar.j().a(new q7f((byte) 2));
            return true;
        }
        psf.b(parcel);
        rzVar.j().a(new tgf((LocationResult) psf.a(parcel, LocationResult.CREATOR), (byte) 2));
        return true;
    }
}
