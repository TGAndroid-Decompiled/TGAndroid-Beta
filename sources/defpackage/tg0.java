package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class tg0 extends c4 {
    public static final Parcelable.Creator<tg0> CREATOR = new pzd((byte) 14);
    public lg0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public mg0 f;
    public pg0 h;
    public qg0 n;
    public sg0 r;
    public rg0 s;
    public ng0 w;
    public jg0 x;
    public kg0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        int i3 = this.d;
        hkf.q(parcel, 5, 4);
        parcel.writeInt(i3);
        hkf.o(parcel, 6, this.e, i);
        hkf.k(parcel, 7, this.f, i);
        hkf.k(parcel, 8, this.h, i);
        hkf.k(parcel, 9, this.n, i);
        hkf.k(parcel, 10, this.r, i);
        hkf.k(parcel, 11, this.s, i);
        hkf.k(parcel, 12, this.w, i);
        hkf.k(parcel, 13, this.x, i);
        hkf.k(parcel, 14, this.y, i);
        hkf.k(parcel, 15, this.H, i);
        hkf.c(parcel, 16, this.I);
        boolean z = this.J;
        hkf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        hkf.s(parcel, r);
    }
}
