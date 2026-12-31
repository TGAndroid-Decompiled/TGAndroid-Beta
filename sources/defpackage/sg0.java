package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class sg0 extends e4 {
    public static final Parcelable.Creator<sg0> CREATOR = new bng((byte) 14);
    public kg0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public lg0 f;
    public og0 h;
    public pg0 n;
    public rg0 r;
    public qg0 s;
    public mg0 w;
    public ig0 x;
    public jg0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        int i3 = this.d;
        o8i.q(parcel, 5, 4);
        parcel.writeInt(i3);
        o8i.o(parcel, 6, this.e, i);
        o8i.k(parcel, 7, this.f, i);
        o8i.k(parcel, 8, this.h, i);
        o8i.k(parcel, 9, this.n, i);
        o8i.k(parcel, 10, this.r, i);
        o8i.k(parcel, 11, this.s, i);
        o8i.k(parcel, 12, this.w, i);
        o8i.k(parcel, 13, this.x, i);
        o8i.k(parcel, 14, this.y, i);
        o8i.k(parcel, 15, this.H, i);
        o8i.c(parcel, 16, this.I);
        boolean z = this.J;
        o8i.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        o8i.s(parcel, r);
    }
}
