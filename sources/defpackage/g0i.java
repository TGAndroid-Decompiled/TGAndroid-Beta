package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class g0i extends e4 {
    public static final Parcelable.Creator<g0i> CREATOR = new avh((byte) 17);
    public Bundle a;
    public sa4[] b;
    public int c;
    public it2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.b(parcel, 1, this.a);
        o8i.o(parcel, 2, this.b, i);
        int i2 = this.c;
        o8i.q(parcel, 3, 4);
        parcel.writeInt(i2);
        o8i.k(parcel, 4, this.d, i);
        o8i.s(parcel, r);
    }
}
