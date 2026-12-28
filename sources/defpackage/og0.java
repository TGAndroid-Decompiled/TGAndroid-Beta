package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class og0 extends c4 {
    public static final Parcelable.Creator<og0> CREATOR = new u0h((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ng0 f;
    public ng0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.l(parcel, 3, this.b);
        wwh.l(parcel, 4, this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.k(parcel, 7, this.f, i);
        wwh.k(parcel, 8, this.h, i);
        wwh.s(parcel, r);
    }
}
