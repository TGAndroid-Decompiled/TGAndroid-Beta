package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class dud extends d7d implements ajf {
    public static final int c = 0;
    public final ry b;

    public dud(ry ryVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = ryVar;
    }

    public final void T() {
        this.b.j().a(new e29(this, (byte) 29));
    }

    public final void U(y96 y96Var) {
        ry ryVar = this.b;
        synchronized (ryVar) {
            y96 y96Var2 = (y96) ryVar.c;
            if (y96Var2 != y96Var) {
                y96Var2.b = null;
                ryVar.c = y96Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        ry ryVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) rod.a(parcel, LocationAvailability.CREATOR);
            rod.b(parcel);
            ryVar.j().a(new hed((byte) 1));
            return true;
        }
        rod.b(parcel);
        ryVar.j().a(new ptd((LocationResult) rod.a(parcel, LocationResult.CREATOR), (byte) 0));
        return true;
    }
}
