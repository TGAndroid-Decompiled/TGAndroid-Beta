package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jg0 extends c4 {
    public static final Parcelable.Creator<jg0> CREATOR = new roe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public ig0 f;
    public ig0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.k(parcel, 7, this.f, i);
        hkf.k(parcel, 8, this.h, i);
        hkf.s(parcel, r);
    }
}
