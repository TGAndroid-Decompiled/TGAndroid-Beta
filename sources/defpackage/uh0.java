package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class uh0 extends c4 {
    public static final Parcelable.Creator<uh0> CREATOR = new d2e((byte) 14);
    public mh0 H;
    public byte[] I;
    public boolean J;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public nh0 f;
    public qh0 h;
    public rh0 n;
    public th0 r;
    public sh0 s;
    public oh0 w;
    public kh0 x;
    public lh0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        int i3 = this.d;
        umf.q(parcel, 5, 4);
        parcel.writeInt(i3);
        umf.o(parcel, 6, this.e, i);
        umf.k(parcel, 7, this.f, i);
        umf.k(parcel, 8, this.h, i);
        umf.k(parcel, 9, this.n, i);
        umf.k(parcel, 10, this.r, i);
        umf.k(parcel, 11, this.s, i);
        umf.k(parcel, 12, this.w, i);
        umf.k(parcel, 13, this.x, i);
        umf.k(parcel, 14, this.y, i);
        umf.k(parcel, 15, this.H, i);
        umf.c(parcel, 16, this.I);
        boolean z = this.J;
        umf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        umf.s(parcel, r);
    }
}
