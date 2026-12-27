package defpackage;

import android.os.Parcel;
public abstract class uyg extends dbf implements a4h {
    public uyg() {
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
        psf.b(parcel);
        t((shg) psf.a(parcel, shg.CREATOR));
        return true;
    }
}
