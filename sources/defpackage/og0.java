package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class og0 extends e4 {
    public static final Parcelable.Creator<og0> CREATOR = new avh((byte) 21);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
