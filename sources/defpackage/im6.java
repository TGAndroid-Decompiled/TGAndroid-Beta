package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class im6 extends e4 {
    public static final Parcelable.Creator<im6> CREATOR = new avh((byte) 10);
    public String a;
    public jm6 b;
    public nye c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.k(parcel, 5, this.c, i);
        o8i.s(parcel, r);
    }
}
