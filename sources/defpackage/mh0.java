package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mh0 extends c4 {
    public static final Parcelable.Creator<mh0> CREATOR = new xpe((byte) 24);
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
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.l(parcel, 7, this.f);
        nlf.l(parcel, 8, this.h);
        nlf.l(parcel, 9, this.n);
        nlf.l(parcel, 10, this.r);
        nlf.l(parcel, 11, this.s);
        nlf.l(parcel, 12, this.w);
        nlf.l(parcel, 13, this.x);
        nlf.l(parcel, 14, this.y);
        nlf.l(parcel, 15, this.H);
        nlf.s(parcel, r);
    }
}
