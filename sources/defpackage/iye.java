package defpackage;

import android.os.Parcel;
public abstract class iye extends mad implements o3f {
    public iye() {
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
        bsd.b(parcel);
        t((fhe) bsd.a(parcel, fhe.CREATOR));
        return true;
    }
}
