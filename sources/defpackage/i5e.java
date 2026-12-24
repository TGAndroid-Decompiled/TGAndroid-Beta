package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class i5e extends hid implements duf {
    public static final int c = 0;
    public final oy b;

    public i5e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new rdd(this, (byte) 8));
    }

    public final void U(ff6 ff6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            ff6 ff6Var2 = (ff6) oyVar.c;
            if (ff6Var2 != ff6Var) {
                ff6Var2.b = null;
                oyVar.c = ff6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        oy oyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) wzd.a(parcel, LocationAvailability.CREATOR);
            wzd.b(parcel);
            oyVar.j().a(new kpd((byte) 1));
            return true;
        }
        wzd.b(parcel);
        oyVar.j().a(new dgd((LocationResult) wzd.a(parcel, LocationResult.CREATOR), (byte) 6));
        return true;
    }
}
