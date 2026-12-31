package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class tzg extends xcg implements goi {
    public static final int c = 0;
    public final yy b;

    public tzg(yy yyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = yyVar;
    }

    public final void T() {
        this.b.k().a(new ina(this, (byte) 20));
    }

    public final void U(lb6 lb6Var) {
        yy yyVar = this.b;
        synchronized (yyVar) {
            lb6 lb6Var2 = (lb6) yyVar.c;
            if (lb6Var2 != lb6Var) {
                lb6Var2.b = null;
                yyVar.c = lb6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        yy yyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) gug.a(parcel, LocationAvailability.CREATOR);
            gug.b(parcel);
            yyVar.k().a(new rhf((byte) 3));
            return true;
        }
        gug.b(parcel);
        yyVar.k().a(new kig((LocationResult) gug.a(parcel, LocationResult.CREATOR), (byte) 2));
        return true;
    }
}
