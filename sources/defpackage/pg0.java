package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pg0 extends c4 {
    public static final Parcelable.Creator<pg0> CREATOR = new pvg((byte) 16);
    public tg0 a;
    public String b;
    public String c;
    public ug0[] d;
    public rg0[] e;
    public String[] f;
    public mg0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 2, this.a, i);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.o(parcel, 5, this.d, i);
        n0i.o(parcel, 6, this.e, i);
        n0i.m(parcel, 7, this.f);
        n0i.o(parcel, 8, this.h, i);
        n0i.s(parcel, r);
    }
}
