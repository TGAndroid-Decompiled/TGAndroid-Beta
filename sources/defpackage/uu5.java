package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uu5 extends e4 {
    public static final Parcelable.Creator<uu5> CREATOR = new kdi((byte) 8);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        int i2 = this.c;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            i2 = 0;
        }
        o8i.q(parcel, 4, 4);
        parcel.writeInt(i2);
        o8i.s(parcel, r);
    }
}
