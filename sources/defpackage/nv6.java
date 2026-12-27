package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nv6 extends c4 {
    public static final Parcelable.Creator<nv6> CREATOR = new ltg((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 3, this.b);
        double d = this.c;
        g6h.q(parcel, 4, 8);
        parcel.writeDouble(d);
        g6h.l(parcel, 5, this.d);
        long j = this.e;
        g6h.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        g6h.q(parcel, 7, 4);
        parcel.writeInt(i3);
        g6h.s(parcel, r);
    }
}
