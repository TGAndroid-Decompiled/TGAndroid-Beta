package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qg0 extends e4 {
    public static final Parcelable.Creator<qg0> CREATOR = new kdi((byte) 5);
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
