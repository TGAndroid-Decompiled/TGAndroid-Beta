package defpackage;

import android.os.Parcel;
public abstract class jxe extends m9d implements p2f {
    public jxe() {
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
        ard.b(parcel);
        t((fge) ard.a(parcel, fge.CREATOR));
        return true;
    }
}
