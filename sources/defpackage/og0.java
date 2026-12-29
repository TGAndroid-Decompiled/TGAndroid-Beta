package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class og0 extends c4 {
    public static final Parcelable.Creator<og0> CREATOR = new o4h((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ng0 f;
    public ng0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.l(parcel, 6, this.e);
        n0i.k(parcel, 7, this.f, i);
        n0i.k(parcel, 8, this.h, i);
        n0i.s(parcel, r);
    }
}
