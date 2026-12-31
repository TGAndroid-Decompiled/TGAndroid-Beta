package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pg0 extends e4 {
    public static final Parcelable.Creator<pg0> CREATOR = new avh((byte) 15);
    public String a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.s(parcel, r);
    }
}
