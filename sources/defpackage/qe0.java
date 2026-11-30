package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qe0 extends c4 {
    public static final Parcelable.Creator<qe0> CREATOR = new exd((byte) 16);
    public ue0 a;
    public String b;
    public String c;
    public ve0[] d;
    public se0[] e;
    public String[] f;
    public ne0[] h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 2, this.a, i);
        a1f.l(parcel, 3, this.b);
        a1f.l(parcel, 4, this.c);
        a1f.o(parcel, 5, this.d, i);
        a1f.o(parcel, 6, this.e, i);
        a1f.m(parcel, 7, this.f);
        a1f.o(parcel, 8, this.h, i);
        a1f.s(parcel, r);
    }
}
