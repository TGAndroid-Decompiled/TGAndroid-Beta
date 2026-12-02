package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mf0 extends c4 {
    public static final Parcelable.Creator<mf0> CREATOR = new z9e((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public lf0 f;
    public lf0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.l(parcel, 6, this.e);
        w4f.k(parcel, 7, this.f, i);
        w4f.k(parcel, 8, this.h, i);
        w4f.s(parcel, r);
    }
}
