package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class urd extends c4 {
    public static final Parcelable.Creator<urd> CREATOR = new ird((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public urd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        hkf.l(parcel, 2, this.b);
        hkf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        hkf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        hkf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        hkf.s(parcel, r);
    }
}
