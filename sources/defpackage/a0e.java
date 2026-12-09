package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class a0e extends zcd implements wof {
    public static final int c = 0;
    public final oy b;

    public a0e(oy oyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = oyVar;
    }

    public final void T() {
        this.b.j().a(new awd(this, (byte) 1));
    }

    public final void U(td6 td6Var) {
        oy oyVar = this.b;
        synchronized (oyVar) {
            td6 td6Var2 = (td6) oyVar.c;
            if (td6Var2 != td6Var) {
                td6Var2.b = null;
                oyVar.c = td6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) nud.a(parcel, LocationAvailability.CREATOR);
            nud.b(parcel);
            oyVar.j().a(new dkd((byte) 1));
            return true;
        }
        nud.b(parcel);
        oyVar.j().a(new dk9((LocationResult) nud.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
