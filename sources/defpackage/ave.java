package defpackage;

import android.os.Parcel;
public abstract class ave extends d7d implements g0f {
    public ave() {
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
        rod.b(parcel);
        t((xde) rod.a(parcel, xde.CREATOR));
        return true;
    }
}
