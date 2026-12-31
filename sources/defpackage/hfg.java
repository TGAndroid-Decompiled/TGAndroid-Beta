package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hfg extends e4 {
    public static final Parcelable.Creator<hfg> CREATOR = new veg((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public hfg(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.l(parcel, 2, this.b);
        o8i.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o8i.s(parcel, r);
    }
}
