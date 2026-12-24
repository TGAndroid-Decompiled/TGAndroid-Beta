package defpackage;

import android.os.Parcel;
public abstract class c6f extends hid implements ibf {
    public c6f() {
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
        wzd.b(parcel);
        t((ape) wzd.a(parcel, ape.CREATOR));
        return true;
    }
}
