package defpackage;

import android.os.Parcel;
public abstract class hye extends lad implements n3f {
    public hye() {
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
        asd.b(parcel);
        t((ehe) asd.a(parcel, ehe.CREATOR));
        return true;
    }
}
