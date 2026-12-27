package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jh0 extends c4 {
    public static final Parcelable.Creator<jh0> CREATOR = new mag((byte) 24);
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
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.l(parcel, 6, this.e);
        g6h.l(parcel, 7, this.f);
        g6h.l(parcel, 8, this.h);
        g6h.l(parcel, 9, this.n);
        g6h.l(parcel, 10, this.r);
        g6h.l(parcel, 11, this.s);
        g6h.l(parcel, 12, this.w);
        g6h.l(parcel, 13, this.x);
        g6h.l(parcel, 14, this.y);
        g6h.l(parcel, 15, this.H);
        g6h.s(parcel, r);
    }
}
