package defpackage;

import android.os.Parcel;
public abstract class fef extends oqd implements ljf {
    public fef() {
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
        z7e.b(parcel);
        t((dxe) z7e.a(parcel, dxe.CREATOR));
        return true;
    }
}
