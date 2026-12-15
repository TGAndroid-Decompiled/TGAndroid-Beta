package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new lee((byte) 24);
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
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.l(parcel, 4, this.c);
        q9f.l(parcel, 5, this.d);
        q9f.l(parcel, 6, this.e);
        q9f.l(parcel, 7, this.f);
        q9f.l(parcel, 8, this.h);
        q9f.l(parcel, 9, this.n);
        q9f.l(parcel, 10, this.r);
        q9f.l(parcel, 11, this.s);
        q9f.l(parcel, 12, this.w);
        q9f.l(parcel, 13, this.x);
        q9f.l(parcel, 14, this.y);
        q9f.l(parcel, 15, this.E);
        q9f.s(parcel, r);
    }
}
