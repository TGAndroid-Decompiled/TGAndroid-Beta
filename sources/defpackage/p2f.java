package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class p2f extends c4 {
    public static final Parcelable.Creator<p2f> CREATOR = new jxe((byte) 17);
    public Bundle a;
    public yb4[] b;
    public int c;
    public ov2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.b(parcel, 1, this.a);
        o9f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        o9f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        o9f.k(parcel, 4, this.d, i);
        o9f.s(parcel, r);
    }
}
