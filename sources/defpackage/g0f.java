package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g0f extends c4 {
    public static final Parcelable.Creator<g0f> CREATOR = new vbh((byte) 9);
    public String a;
    public String b;
    public ovd c;
    public ffe d;
    public ffe e;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.k(parcel, 4, this.c, i);
        g6h.k(parcel, 5, this.d, i);
        g6h.k(parcel, 6, this.e, i);
        g6h.s(parcel, r);
    }
}
