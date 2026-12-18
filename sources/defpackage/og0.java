package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class og0 extends c4 {
    public static final Parcelable.Creator<og0> CREATOR = new s7f((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 2, this.a);
        hkf.l(parcel, 3, this.b);
        hkf.l(parcel, 4, this.c);
        hkf.l(parcel, 5, this.d);
        hkf.l(parcel, 6, this.e);
        hkf.l(parcel, 7, this.f);
        hkf.l(parcel, 8, this.h);
        hkf.s(parcel, r);
    }
}
