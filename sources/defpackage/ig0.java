package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class ig0 extends c4 {
    public static final Parcelable.Creator<ig0> CREATOR = new tod((byte) 14);
    public ag0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public bg0 f;
    public eg0 h;
    public fg0 n;
    public hg0 r;
    public gg0 s;
    public cg0 w;
    public yf0 x;
    public zf0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        int i2 = this.a;
        c9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        c9f.l(parcel, 3, this.b);
        c9f.l(parcel, 4, this.c);
        int i3 = this.d;
        c9f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        c9f.o(parcel, 6, this.e, i);
        c9f.k(parcel, 7, this.f, i);
        c9f.k(parcel, 8, this.h, i);
        c9f.k(parcel, 9, this.n, i);
        c9f.k(parcel, 10, this.r, i);
        c9f.k(parcel, 11, this.s, i);
        c9f.k(parcel, 12, this.w, i);
        c9f.k(parcel, 13, this.x, i);
        c9f.k(parcel, 14, this.y, i);
        c9f.k(parcel, 15, this.E, i);
        c9f.c(parcel, 16, this.F);
        boolean z = this.G;
        c9f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        c9f.s(parcel, r);
    }
}
