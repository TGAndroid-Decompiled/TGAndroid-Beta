package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class vcd extends c4 {
    public static final Parcelable.Creator<vcd> CREATOR = new jcd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public vcd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.l(parcel, 2, this.b);
        v4f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        v4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        v4f.s(parcel, r);
    }
}
