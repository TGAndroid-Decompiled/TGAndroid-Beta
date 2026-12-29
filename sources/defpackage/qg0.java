package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qg0 extends c4 {
    public static final Parcelable.Creator<qg0> CREATOR = new o4h((byte) 24);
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
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.l(parcel, 7, this.f);
        n0i.l(parcel, 8, this.h);
        n0i.l(parcel, 9, this.n);
        n0i.l(parcel, 10, this.r);
        n0i.l(parcel, 11, this.s);
        n0i.l(parcel, 12, this.w);
        n0i.l(parcel, 13, this.x);
        n0i.l(parcel, 14, this.y);
        n0i.l(parcel, 15, this.H);
        n0i.s(parcel, r);
    }
}
