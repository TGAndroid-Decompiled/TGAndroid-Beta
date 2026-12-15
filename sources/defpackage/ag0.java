package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new hee((byte) 24);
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
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.l(parcel, 4, this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.l(parcel, 7, this.f);
        m9f.l(parcel, 8, this.h);
        m9f.l(parcel, 9, this.n);
        m9f.l(parcel, 10, this.r);
        m9f.l(parcel, 11, this.s);
        m9f.l(parcel, 12, this.w);
        m9f.l(parcel, 13, this.x);
        m9f.l(parcel, 14, this.y);
        m9f.l(parcel, 15, this.E);
        m9f.s(parcel, r);
    }
}
