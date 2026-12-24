package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mh0 extends c4 {
    public static final Parcelable.Creator<mh0> CREATOR = new gre((byte) 24);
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
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.l(parcel, 7, this.f);
        umf.l(parcel, 8, this.h);
        umf.l(parcel, 9, this.n);
        umf.l(parcel, 10, this.r);
        umf.l(parcel, 11, this.s);
        umf.l(parcel, 12, this.w);
        umf.l(parcel, 13, this.x);
        umf.l(parcel, 14, this.y);
        umf.l(parcel, 15, this.H);
        umf.s(parcel, r);
    }
}
