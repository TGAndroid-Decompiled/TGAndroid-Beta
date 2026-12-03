package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class of0 extends c4 {
    public static final Parcelable.Creator<of0> CREATOR = new z0e((byte) 16);
    public sf0 a;
    public String b;
    public String c;
    public tf0[] d;
    public qf0[] e;
    public String[] f;
    public lf0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 2, this.a, i);
        v4f.l(parcel, 3, this.b);
        v4f.l(parcel, 4, this.c);
        v4f.o(parcel, 5, this.d, i);
        v4f.o(parcel, 6, this.e, i);
        v4f.m(parcel, 7, this.f);
        v4f.o(parcel, 8, this.h, i);
        v4f.s(parcel, r);
    }
}
