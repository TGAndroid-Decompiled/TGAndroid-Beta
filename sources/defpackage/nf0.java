package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nf0 extends c4 {
    public static final Parcelable.Creator<nf0> CREATOR = new obe((byte) 1);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public mf0 f;
    public mf0 h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 2, this.a);
        q6f.l(parcel, 3, this.b);
        q6f.l(parcel, 4, this.c);
        q6f.l(parcel, 5, this.d);
        q6f.l(parcel, 6, this.e);
        q6f.k(parcel, 7, this.f, i);
        q6f.k(parcel, 8, this.h, i);
        q6f.s(parcel, r);
    }
}
