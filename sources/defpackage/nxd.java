package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class nxd extends lad implements imf {
    public static final int c = 0;
    public final ey b;

    public nxd(ey eyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = eyVar;
    }

    public final void T() {
        this.b.j().a(new v59(this, (byte) 28));
    }

    public final void U(zb6 zb6Var) {
        ey eyVar = this.b;
        synchronized (eyVar) {
            zb6 zb6Var2 = (zb6) eyVar.c;
            if (zb6Var2 != zb6Var) {
                zb6Var2.b = null;
                eyVar.c = zb6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        ey eyVar = this.b;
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
            eyVar.j().a(new phd((byte) 1));
            return true;
        }
        asd.b(parcel);
        eyVar.j().a(new yc9((LocationResult) asd.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
