package defpackage;

import android.os.Parcel;
public abstract class off extends xrd implements ukf {
    public off() {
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
        i9e.b(parcel);
        t((mye) i9e.a(parcel, mye.CREATOR));
        return true;
    }
}
