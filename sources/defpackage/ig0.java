package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ig0 extends e4 {
    public static final Parcelable.Creator<ig0> CREATOR = new cch((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public hg0 f;
    public hg0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.k(parcel, 7, this.f, i);
        o8i.k(parcel, 8, this.h, i);
        o8i.s(parcel, r);
    }
}
