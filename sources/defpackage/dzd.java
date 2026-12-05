package defpackage;

import android.os.Parcel;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
public final class dzd extends acd implements xnf {
    public static final int c = 0;
    public final ey b;

    public dzd(ey eyVar) {
        super("com.google.android.gms.location.ILocationCallback", (byte) 8);
        this.b = eyVar;
    }

    public final void T() {
        this.b.j().a(new hkd(this, (byte) 3));
    }

    public final void U(jc6 jc6Var) {
        ey eyVar = this.b;
        synchronized (eyVar) {
            jc6 jc6Var2 = (jc6) eyVar.c;
            if (jc6Var2 != jc6Var) {
                jc6Var2.b = null;
                eyVar.c = jc6Var;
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
            LocationAvailability locationAvailability = (LocationAvailability) qtd.a(parcel, LocationAvailability.CREATOR);
            qtd.b(parcel);
            eyVar.j().a(new ejd((byte) 1));
            return true;
        }
        qtd.b(parcel);
        eyVar.j().a(new mc9((LocationResult) qtd.a(parcel, LocationResult.CREATOR), (byte) 27));
        return true;
    }
}
