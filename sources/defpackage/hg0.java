package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class hg0 extends c4 {
    public static final Parcelable.Creator<hg0> CREATOR = new ind((byte) 14);
    public zf0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public ag0 f;
    public dg0 h;
    public eg0 n;
    public gg0 r;
    public fg0 s;
    public bg0 w;
    public xf0 x;
    public yf0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        r7f.l(parcel, 3, this.b);
        r7f.l(parcel, 4, this.c);
        int i3 = this.d;
        r7f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        r7f.o(parcel, 6, this.e, i);
        r7f.k(parcel, 7, this.f, i);
        r7f.k(parcel, 8, this.h, i);
        r7f.k(parcel, 9, this.n, i);
        r7f.k(parcel, 10, this.r, i);
        r7f.k(parcel, 11, this.s, i);
        r7f.k(parcel, 12, this.w, i);
        r7f.k(parcel, 13, this.x, i);
        r7f.k(parcel, 14, this.y, i);
        r7f.k(parcel, 15, this.E, i);
        r7f.c(parcel, 16, this.F);
        boolean z = this.G;
        r7f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        r7f.s(parcel, r);
    }
}
