package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class uh0 extends c4 {
    public static final Parcelable.Creator<uh0> CREATOR = new u0e((byte) 14);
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
        int r = nlf.r(parcel, 20293);
        int i2 = this.a;
        nlf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        int i3 = this.d;
        nlf.q(parcel, 5, 4);
        parcel.writeInt(i3);
        nlf.o(parcel, 6, this.e, i);
        nlf.k(parcel, 7, this.f, i);
        nlf.k(parcel, 8, this.h, i);
        nlf.k(parcel, 9, this.n, i);
        nlf.k(parcel, 10, this.r, i);
        nlf.k(parcel, 11, this.s, i);
        nlf.k(parcel, 12, this.w, i);
        nlf.k(parcel, 13, this.x, i);
        nlf.k(parcel, 14, this.y, i);
        nlf.k(parcel, 15, this.H, i);
        nlf.c(parcel, 16, this.I);
        boolean z = this.J;
        nlf.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        nlf.s(parcel, r);
    }
}
