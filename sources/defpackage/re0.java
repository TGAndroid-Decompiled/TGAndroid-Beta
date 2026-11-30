package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class re0 extends c4 {
    public static final Parcelable.Creator<re0> CREATOR = new d6e((byte) 24);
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
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.l(parcel, 7, this.f);
        a1f.l(parcel, 8, this.h);
        a1f.l(parcel, 9, this.n);
        a1f.l(parcel, 10, this.r);
        a1f.l(parcel, 11, this.s);
        a1f.l(parcel, 12, this.w);
        a1f.l(parcel, 13, this.x);
        a1f.l(parcel, 14, this.y);
        a1f.l(parcel, 15, this.E);
        a1f.s(parcel, r);
    }
}
