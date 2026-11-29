package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qf0 extends c4 {
    public static final Parcelable.Creator<qf0> CREATOR = new rxd((byte) 16);
    public uf0 a;
    public String b;
    public String c;
    public vf0[] d;
    public sf0[] e;
    public String[] f;
    public nf0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 2, this.a, i);
        m1f.l(parcel, 3, this.b);
        m1f.l(parcel, 4, this.c);
        m1f.o(parcel, 5, this.d, i);
        m1f.o(parcel, 6, this.e, i);
        m1f.m(parcel, 7, this.f);
        m1f.o(parcel, 8, this.h, i);
        m1f.s(parcel, r);
    }
}
