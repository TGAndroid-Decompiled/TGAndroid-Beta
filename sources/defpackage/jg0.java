package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jg0 extends e4 {
    public static final Parcelable.Creator<jg0> CREATOR = new d3h((byte) 16);
    public ng0 a;
    public String b;
    public String c;
    public og0[] d;
    public lg0[] e;
    public String[] f;
    public gg0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 2, this.a, i);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.o(parcel, 5, this.d, i);
        o8i.o(parcel, 6, this.e, i);
        o8i.m(parcel, 7, this.f);
        o8i.o(parcel, 8, this.h, i);
        o8i.s(parcel, r);
    }
}
