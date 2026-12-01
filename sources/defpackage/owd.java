package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class owd extends n9d implements jlf {
    public static final int c = 0;
    public final px b;

    public owd(px pxVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = pxVar;
    }

    public final void T() {
        this.b.j().a(new osd(this, (byte) 1));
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
            LocationAvailability locationAvailability = (LocationAvailability) brd.a(parcel, LocationAvailability.CREATOR);
            brd.b(parcel);
            pxVar.j().a(new rgd((byte) 1));
            return true;
        }
        brd.b(parcel);
        pxVar.j().a(new zed((LocationResult) brd.a(parcel, LocationResult.CREATOR), (byte) 2));
        return true;
    }
}
