package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lg0 extends c4 {
    public static final Parcelable.Creator<lg0> CREATOR = new roe((byte) 24);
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
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.l(parcel, 9, this.n);
        hkf.l(parcel, 10, this.r);
        hkf.l(parcel, 11, this.s);
        hkf.l(parcel, 12, this.w);
        hkf.l(parcel, 13, this.x);
        hkf.l(parcel, 14, this.y);
        hkf.l(parcel, 15, this.H);
        hkf.s(parcel, r);
    }
}
