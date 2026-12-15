package defpackage;

import android.os.Parcel;
public abstract class s2f extends ved implements y7f {
    public s2f() {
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
        kwd.b(parcel);
        t((ple) kwd.a(parcel, ple.CREATOR));
        return true;
    }
}
