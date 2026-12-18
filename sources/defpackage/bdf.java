package defpackage;

import android.os.Parcel;
public abstract class bdf extends jpd implements hif {
    public bdf() {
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
        t6e.b(parcel);
        t((yve) t6e.a(parcel, yve.CREATOR));
        return true;
    }
}
