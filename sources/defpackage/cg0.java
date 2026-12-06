package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new pmd((byte) 14);
    public uf0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public vf0 f;
    public yf0 h;
    public zf0 n;
    public bg0 r;
    public ag0 s;
    public wf0 w;
    public sf0 x;
    public tf0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        int i2 = this.a;
        u6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u6f.l(parcel, 3, this.b);
        u6f.l(parcel, 4, this.c);
        int i3 = this.d;
        u6f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        u6f.o(parcel, 6, this.e, i);
        u6f.k(parcel, 7, this.f, i);
        u6f.k(parcel, 8, this.h, i);
        u6f.k(parcel, 9, this.n, i);
        u6f.k(parcel, 10, this.r, i);
        u6f.k(parcel, 11, this.s, i);
        u6f.k(parcel, 12, this.w, i);
        u6f.k(parcel, 13, this.x, i);
        u6f.k(parcel, 14, this.y, i);
        u6f.k(parcel, 15, this.E, i);
        u6f.c(parcel, 16, this.F);
        boolean z = this.G;
        u6f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        u6f.s(parcel, r);
    }
}
