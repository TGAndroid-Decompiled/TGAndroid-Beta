package defpackage;

import android.os.Parcel;
public abstract class gxe extends j9d implements m2f {
    public gxe() {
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
        xqd.b(parcel);
        t((cge) xqd.a(parcel, cge.CREATOR));
        return true;
    }
}
