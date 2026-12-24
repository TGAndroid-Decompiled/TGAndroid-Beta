package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ag0 extends c4 {
    public static final Parcelable.Creator<ag0> CREATOR = new uhe((byte) 24);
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
        int r = ucf.r(parcel, 20293);
        ucf.l(parcel, 2, this.a);
        ucf.l(parcel, 3, this.b);
        ucf.l(parcel, 4, this.c);
        ucf.l(parcel, 5, this.d);
        ucf.l(parcel, 6, this.e);
        ucf.l(parcel, 7, this.f);
        ucf.l(parcel, 8, this.h);
        ucf.l(parcel, 9, this.n);
        ucf.l(parcel, 10, this.r);
        ucf.l(parcel, 11, this.s);
        ucf.l(parcel, 12, this.w);
        ucf.l(parcel, 13, this.x);
        ucf.l(parcel, 14, this.y);
        ucf.l(parcel, 15, this.E);
        ucf.s(parcel, r);
    }
}
