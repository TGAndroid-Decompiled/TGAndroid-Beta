package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kh0 extends c4 {
    public static final Parcelable.Creator<kh0> CREATOR = new xpe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public jh0 f;
    public jh0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.l(parcel, 4, this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.k(parcel, 7, this.f, i);
        nlf.k(parcel, 8, this.h, i);
        nlf.s(parcel, r);
    }
}
