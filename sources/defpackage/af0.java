package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class af0 extends c4 {
    public static final Parcelable.Creator<af0> CREATOR = new zzd((byte) 16);
    public ef0 a;
    public String b;
    public String c;
    public ff0[] d;
    public cf0[] e;
    public String[] f;
    public xe0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.k(parcel, 2, this.a, i);
        x3f.l(parcel, 3, this.b);
        x3f.l(parcel, 4, this.c);
        x3f.o(parcel, 5, this.d, i);
        x3f.o(parcel, 6, this.e, i);
        x3f.m(parcel, 7, this.f);
        x3f.o(parcel, 8, this.h, i);
        x3f.s(parcel, r);
    }
}
