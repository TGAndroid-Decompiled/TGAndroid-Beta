package defpackage;

import android.os.Parcel;
public abstract class vsh extends h5g implements byh {
    public vsh() {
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
        rmg.b(parcel);
        t((ubh) rmg.a(parcel, ubh.CREATOR));
        return true;
    }
}
