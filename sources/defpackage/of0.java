package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class of0 extends c4 {
    public static final Parcelable.Creator<of0> CREATOR = new z9e((byte) 24);
    public String E;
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
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.l(parcel, 7, this.f);
        w4f.l(parcel, 8, this.h);
        w4f.l(parcel, 9, this.n);
        w4f.l(parcel, 10, this.r);
        w4f.l(parcel, 11, this.s);
        w4f.l(parcel, 12, this.w);
        w4f.l(parcel, 13, this.x);
        w4f.l(parcel, 14, this.y);
        w4f.l(parcel, 15, this.E);
        w4f.s(parcel, r);
    }
}
