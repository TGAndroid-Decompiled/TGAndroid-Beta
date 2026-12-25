package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lh0 extends c4 {
    public static final Parcelable.Creator<lh0> CREATOR = new yge((byte) 16);
    public ph0 a;
    public String b;
    public String c;
    public qh0[] d;
    public nh0[] e;
    public String[] f;
    public ih0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 2, this.a, i);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.o(parcel, 5, this.d, i);
        nlf.o(parcel, 6, this.e, i);
        nlf.m(parcel, 7, this.f);
        nlf.o(parcel, 8, this.h, i);
        nlf.s(parcel, r);
    }
}
