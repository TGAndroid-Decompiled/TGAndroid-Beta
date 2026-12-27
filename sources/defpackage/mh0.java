package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mh0 extends c4 {
    public static final Parcelable.Creator<mh0> CREATOR = new ltg((byte) 2);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String h;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.l(parcel, 6, this.e);
        g6h.l(parcel, 7, this.f);
        g6h.l(parcel, 8, this.h);
        g6h.s(parcel, r);
    }
}
