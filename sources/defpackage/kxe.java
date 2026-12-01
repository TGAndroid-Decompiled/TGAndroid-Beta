package defpackage;

import android.os.Parcel;
public abstract class kxe extends n9d implements q2f {
    public kxe() {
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
        brd.b(parcel);
        t((gge) brd.a(parcel, gge.CREATOR));
        return true;
    }
}
