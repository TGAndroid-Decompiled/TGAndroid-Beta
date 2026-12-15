package defpackage;

import android.os.Parcel;
public abstract class g2f extends ked implements m7f {
    public g2f() {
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
        yvd.b(parcel);
        t((dle) yvd.a(parcel, dle.CREATOR));
        return true;
    }
}
