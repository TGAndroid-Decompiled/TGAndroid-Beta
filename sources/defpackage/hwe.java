package defpackage;

import android.os.Parcel;
public abstract class hwe extends j8d implements n1f {
    public hwe() {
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
        xpd.b(parcel);
        t((dfe) xpd.a(parcel, dfe.CREATOR));
        return true;
    }
}
