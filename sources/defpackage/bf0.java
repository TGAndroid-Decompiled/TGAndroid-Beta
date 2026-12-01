package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bf0 extends c4 {
    public static final Parcelable.Creator<bf0> CREATOR = new z8e((byte) 24);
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
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.l(parcel, 6, this.e);
        x3f.l(parcel, 7, this.f);
        x3f.l(parcel, 8, this.h);
        x3f.l(parcel, 9, this.n);
        x3f.l(parcel, 10, this.r);
        x3f.l(parcel, 11, this.s);
        x3f.l(parcel, 12, this.w);
        x3f.l(parcel, 13, this.x);
        x3f.l(parcel, 14, this.y);
        x3f.l(parcel, 15, this.E);
        x3f.s(parcel, r);
    }
}
