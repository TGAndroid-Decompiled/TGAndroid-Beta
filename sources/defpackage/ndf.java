package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ndf extends c4 {
    public static final Parcelable.Creator<ndf> CREATOR = new bdf((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public ndf(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 2, this.b);
        g6h.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        g6h.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        g6h.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        g6h.s(parcel, r);
    }
}
