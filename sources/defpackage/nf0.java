package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nf0 extends c4 {
    public static final Parcelable.Creator<nf0> CREATOR = new a1e((byte) 16);
    public rf0 a;
    public String b;
    public String c;
    public sf0[] d;
    public pf0[] e;
    public String[] f;
    public kf0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 2, this.a, i);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.o(parcel, 5, this.d, i);
        w4f.o(parcel, 6, this.e, i);
        w4f.m(parcel, 7, this.f);
        w4f.o(parcel, 8, this.h, i);
        w4f.s(parcel, r);
    }
}
