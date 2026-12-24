package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hud extends c4 {
    public static final Parcelable.Creator<hud> CREATOR = new vtd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public hud(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.l(parcel, 2, this.b);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        umf.s(parcel, r);
    }
}
