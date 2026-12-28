package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qg0 extends c4 {
    public static final Parcelable.Creator<qg0> CREATOR = new u0h((byte) 24);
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
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.l(parcel, 7, this.f);
        wwh.l(parcel, 8, this.h);
        wwh.l(parcel, 9, this.n);
        wwh.l(parcel, 10, this.r);
        wwh.l(parcel, 11, this.s);
        wwh.l(parcel, 12, this.w);
        wwh.l(parcel, 13, this.x);
        wwh.l(parcel, 14, this.y);
        wwh.l(parcel, 15, this.H);
        wwh.s(parcel, r);
    }
}
