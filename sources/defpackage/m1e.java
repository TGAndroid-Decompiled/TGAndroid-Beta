package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class m1e extends ked implements hqf {
    public static final int c = 0;
    public final oy b;

    public m1e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new rid(this, (byte) 5));
    }

    public final void U(oe6 oe6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            oe6 oe6Var2 = (oe6) oyVar.c;
            if (oe6Var2 != oe6Var) {
                oe6Var2.b = null;
                oyVar.c = oe6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) yvd.a(parcel, LocationAvailability.CREATOR);
            yvd.b(parcel);
            oyVar.j().a(new pld((byte) 1));
            return true;
        }
        yvd.b(parcel);
        oyVar.j().a(new mid((LocationResult) yvd.a(parcel, LocationResult.CREATOR), (byte) 5));
        return true;
    }
}
