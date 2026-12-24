package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lh0 extends c4 {
    public static final Parcelable.Creator<lh0> CREATOR = new hie((byte) 16);
    public ph0 a;
    public String b;
    public String c;
    public qh0[] d;
    public nh0[] e;
    public String[] f;
    public ih0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.k(parcel, 2, this.a, i);
        umf.l(parcel, 3, this.b);
        umf.l(parcel, 4, this.c);
        umf.o(parcel, 5, this.d, i);
        umf.o(parcel, 6, this.e, i);
        umf.m(parcel, 7, this.f);
        umf.o(parcel, 8, this.h, i);
        umf.s(parcel, r);
    }
}
