package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bf0 extends c4 {
    public static final Parcelable.Creator<bf0> CREATOR = new a9e((byte) 24);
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
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        y3f.l(parcel, 5, this.d);
        y3f.l(parcel, 6, this.e);
        y3f.l(parcel, 7, this.f);
        y3f.l(parcel, 8, this.h);
        y3f.l(parcel, 9, this.n);
        y3f.l(parcel, 10, this.r);
        y3f.l(parcel, 11, this.s);
        y3f.l(parcel, 12, this.w);
        y3f.l(parcel, 13, this.x);
        y3f.l(parcel, 14, this.y);
        y3f.l(parcel, 15, this.E);
        y3f.s(parcel, r);
    }
}
