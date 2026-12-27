package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mv6 extends c4 {
    public static final Parcelable.Creator<mv6> CREATOR = new ltg((byte) 10);
    public String a;
    public nv6 b;
    public ovd c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.k(parcel, 5, this.c, i);
        g6h.s(parcel, r);
    }
}
