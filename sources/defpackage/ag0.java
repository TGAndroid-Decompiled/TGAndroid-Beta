package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new xde((byte) 24);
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
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        c9f.l(parcel, 5, this.d);
        c9f.l(parcel, 6, this.e);
        c9f.l(parcel, 7, this.f);
        c9f.l(parcel, 8, this.h);
        c9f.l(parcel, 9, this.n);
        c9f.l(parcel, 10, this.r);
        c9f.l(parcel, 11, this.s);
        c9f.l(parcel, 12, this.w);
        c9f.l(parcel, 13, this.x);
        c9f.l(parcel, 14, this.y);
        c9f.l(parcel, 15, this.E);
        c9f.s(parcel, r);
    }
}
