package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rg0 extends e4 {
    public static final Parcelable.Creator<rg0> CREATOR = new avh((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        int i2 = this.c;
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o8i.s(parcel, r);
    }
}
