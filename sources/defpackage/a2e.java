package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class a2e extends xed implements vqf {
    public static final int c = 0;
    public final oy b;

    public a2e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new ejd(this, (byte) 5));
    }

    public final void U(te6 te6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            te6 te6Var2 = (te6) oyVar.c;
            if (te6Var2 != te6Var) {
                te6Var2.b = null;
                oyVar.c = te6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) mwd.a(parcel, LocationAvailability.CREATOR);
            mwd.b(parcel);
            oyVar.j().a(new cmd((byte) 1));
            return true;
        }
        mwd.b(parcel);
        oyVar.j().a(new zid((LocationResult) mwd.a(parcel, LocationResult.CREATOR), (byte) 5));
        return true;
    }
}
