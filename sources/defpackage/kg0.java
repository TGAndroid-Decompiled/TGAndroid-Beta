package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kg0 extends e4 {
    public static final Parcelable.Creator<kg0> CREATOR = new cch((byte) 24);
    public String H;
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;
    public String n;
    public String r;
    public String s;
    public String w;
    public String x;
    public String y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.l(parcel, 6, this.e);
        o8i.l(parcel, 7, this.f);
        o8i.l(parcel, 8, this.h);
        o8i.l(parcel, 9, this.n);
        o8i.l(parcel, 10, this.r);
        o8i.l(parcel, 11, this.s);
        o8i.l(parcel, 12, this.w);
        o8i.l(parcel, 13, this.x);
        o8i.l(parcel, 14, this.y);
        o8i.l(parcel, 15, this.H);
        o8i.s(parcel, r);
    }
}
