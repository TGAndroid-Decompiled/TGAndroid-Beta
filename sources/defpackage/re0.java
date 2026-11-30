package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class re0 extends c4 {
    public static final Parcelable.Creator<re0> CREATOR = new w7e((byte) 24);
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
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.l(parcel, 4, this.c);
        u2f.l(parcel, 5, this.d);
        u2f.l(parcel, 6, this.e);
        u2f.l(parcel, 7, this.f);
        u2f.l(parcel, 8, this.h);
        u2f.l(parcel, 9, this.n);
        u2f.l(parcel, 10, this.r);
        u2f.l(parcel, 11, this.s);
        u2f.l(parcel, 12, this.w);
        u2f.l(parcel, 13, this.x);
        u2f.l(parcel, 14, this.y);
        u2f.l(parcel, 15, this.E);
        u2f.s(parcel, r);
    }
}
