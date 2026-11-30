package defpackage;

import android.os.Parcel;
public abstract class oue extends r6d implements uze {
    public oue() {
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
        fod.b(parcel);
        t((jde) fod.a(parcel, jde.CREATOR));
        return true;
    }
}
