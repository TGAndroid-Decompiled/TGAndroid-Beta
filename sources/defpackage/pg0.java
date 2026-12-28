package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pg0 extends c4 {
    public static final Parcelable.Creator<pg0> CREATOR = new urg((byte) 16);
    public tg0 a;
    public String b;
    public String c;
    public ug0[] d;
    public rg0[] e;
    public String[] f;
    public mg0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 2, this.a, i);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.o(parcel, 5, this.d, i);
        wwh.o(parcel, 6, this.e, i);
        wwh.m(parcel, 7, this.f);
        wwh.o(parcel, 8, this.h, i);
        wwh.s(parcel, r);
    }
}
