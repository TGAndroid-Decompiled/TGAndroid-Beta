package defpackage;

import android.os.Parcel;
public abstract class j0i extends xcg implements p5i {
    public j0i() {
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
        gug.b(parcel);
        t((ijh) gug.a(parcel, ijh.CREATOR));
        return true;
    }
}
