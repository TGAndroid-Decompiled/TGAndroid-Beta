package defpackage;

import android.os.Parcel;
public abstract class n0f extends scd implements t5f {
    public n0f() {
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
        hud.b(parcel);
        t((lje) hud.a(parcel, lje.CREATOR));
        return true;
    }
}
