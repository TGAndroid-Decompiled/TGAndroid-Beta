package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pf0 extends c4 {
    public static final Parcelable.Creator<pf0> CREATOR = new obe((byte) 24);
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
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.l(parcel, 6, this.e);
        q6f.l(parcel, 7, this.f);
        q6f.l(parcel, 8, this.h);
        q6f.l(parcel, 9, this.n);
        q6f.l(parcel, 10, this.r);
        q6f.l(parcel, 11, this.s);
        q6f.l(parcel, 12, this.w);
        q6f.l(parcel, 13, this.x);
        q6f.l(parcel, 14, this.y);
        q6f.l(parcel, 15, this.E);
        q6f.s(parcel, r);
    }
}
