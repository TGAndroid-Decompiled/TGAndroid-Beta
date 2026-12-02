package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class oxd extends mad implements jmf {
    public static final int c = 0;
    public final dy b;

    public oxd(dy dyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = dyVar;
    }

    public final void T() {
        this.b.j().a(new v59(this, (byte) 28));
    }

    public final void U(yb6 yb6Var) {
        dy dyVar = this.b;
        synchronized (dyVar) {
            yb6 yb6Var2 = (yb6) dyVar.c;
            if (yb6Var2 != yb6Var) {
                yb6Var2.b = null;
                dyVar.c = yb6Var;
            }
        }
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        dy dyVar = this.b;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                T();
                return true;
            }
            LocationAvailability locationAvailability = (LocationAvailability) bsd.a(parcel, LocationAvailability.CREATOR);
            bsd.b(parcel);
            dyVar.j().a(new qhd((byte) 1));
            return true;
        }
        bsd.b(parcel);
        dyVar.j().a(new yc9((LocationResult) bsd.a(parcel, LocationResult.CREATOR), (byte) 25));
        return true;
    }
}
