package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class af0 extends c4 {
    public static final Parcelable.Creator<af0> CREATOR = new wzd((byte) 16);
    public ef0 a;
    public String b;
    public String c;
    public ff0[] d;
    public cf0[] e;
    public String[] f;
    public xe0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.k(parcel, 2, this.a, i);
        u3f.l(parcel, 3, this.b);
        u3f.l(parcel, 4, this.c);
        u3f.o(parcel, 5, this.d, i);
        u3f.o(parcel, 6, this.e, i);
        u3f.m(parcel, 7, this.f);
        u3f.o(parcel, 8, this.h, i);
        u3f.s(parcel, r);
    }
}
