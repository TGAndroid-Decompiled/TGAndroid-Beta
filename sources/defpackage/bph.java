package defpackage;

import android.os.Parcel;
public abstract class bph extends n1g implements huh {
    public bph() {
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
        xig.b(parcel);
        t((a8h) xig.a(parcel, a8h.CREATOR));
        return true;
    }
}
