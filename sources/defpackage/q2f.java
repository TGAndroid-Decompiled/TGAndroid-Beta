package defpackage;

import android.os.Parcel;
public abstract class q2f extends ted implements w7f {
    public q2f() {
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
        iwd.b(parcel);
        t((nle) iwd.a(parcel, nle.CREATOR));
        return true;
    }
}
