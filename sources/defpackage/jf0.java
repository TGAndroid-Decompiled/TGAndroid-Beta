package defpackage;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
public final class jf0 extends c4 {
    public static final Parcelable.Creator<jf0> CREATOR = new vjd((byte) 14);
    public bf0 E;
    public byte[] F;
    public boolean G;
    public int a;
    public String b;
    public String c;
    public int d;
    public Point[] e;
    public cf0 f;
    public ff0 h;
    public gf0 n;
    public if0 r;
    public hf0 s;
    public df0 w;
    public ze0 x;
    public af0 y;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        int i2 = this.a;
        y3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        y3f.l(parcel, 3, this.b);
        y3f.l(parcel, 4, this.c);
        int i3 = this.d;
        y3f.q(parcel, 5, 4);
        parcel.writeInt(i3);
        y3f.o(parcel, 6, this.e, i);
        y3f.k(parcel, 7, this.f, i);
        y3f.k(parcel, 8, this.h, i);
        y3f.k(parcel, 9, this.n, i);
        y3f.k(parcel, 10, this.r, i);
        y3f.k(parcel, 11, this.s, i);
        y3f.k(parcel, 12, this.w, i);
        y3f.k(parcel, 13, this.x, i);
        y3f.k(parcel, 14, this.y, i);
        y3f.k(parcel, 15, this.E, i);
        y3f.c(parcel, 16, this.F);
        boolean z = this.G;
        y3f.q(parcel, 17, 4);
        parcel.writeInt(z ? 1 : 0);
        y3f.s(parcel, r);
    }
}
