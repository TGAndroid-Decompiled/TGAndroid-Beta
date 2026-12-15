package defpackage;

import android.os.Parcel;
public abstract class u2f extends xed implements a8f {
    public u2f() {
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
        mwd.b(parcel);
        t((rle) mwd.a(parcel, rle.CREATOR));
        return true;
    }
}
