package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class rh0 extends c4 {
    public static final Parcelable.Creator<rh0> CREATOR = new klf((byte) 14);
    public jh0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public kh0 f;
    public nh0 h;
    public oh0 n;
    public qh0 r;
    public ph0 s;
    public lh0 w;
    public hh0 x;
    public ih0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        int i3 = this.d;
        g6h.q(parcel, 5, 4);
        parcel.writeInt(i3);
        g6h.o(parcel, 6, this.e, i);
        g6h.k(parcel, 7, this.f, i);
        g6h.k(parcel, 8, this.h, i);
        g6h.k(parcel, 9, this.n, i);
        g6h.k(parcel, 10, this.r, i);
        g6h.k(parcel, 11, this.s, i);
        g6h.k(parcel, 12, this.w, i);
        g6h.k(parcel, 13, this.x, i);
        g6h.k(parcel, 14, this.y, i);
        g6h.k(parcel, 15, this.H, i);
        g6h.c(parcel, 16, this.I);
        boolean z = this.J;
        g6h.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.s(parcel, r);
    }
}
