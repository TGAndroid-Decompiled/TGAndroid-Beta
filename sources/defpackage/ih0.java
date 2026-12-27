package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new n1g((byte) 16);
    public mh0 a;
    public String b;
    public String c;
    public nh0[] d;
    public kh0[] e;
    public String[] f;
    public fh0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.k(parcel, 2, this.a, i);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.o(parcel, 5, this.d, i);
        g6h.o(parcel, 6, this.e, i);
        g6h.m(parcel, 7, this.f);
        g6h.o(parcel, 8, this.h, i);
        g6h.s(parcel, r);
    }
}
