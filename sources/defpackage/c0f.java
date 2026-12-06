package defpackage;

import android.os.Parcel;
public abstract class c0f extends gcd implements i5f {
    public c0f() {
        super("com.google.android.gms.location.internal.IFusedLocationProviderCallback", (byte) 8);
    }

    @Override
    public final boolean e(Parcel parcel, int i) {
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            zze();
            return true;
        }
        vtd.b(parcel);
        t((zie) vtd.a(parcel, zie.CREATOR));
        return true;
    }
}
