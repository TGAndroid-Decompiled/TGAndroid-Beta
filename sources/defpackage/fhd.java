package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fhd extends c4 {
    public static final Parcelable.Creator<fhd> CREATOR = new tgd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public fhd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o9f.l(parcel, 2, this.b);
        o9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        o9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        o9f.s(parcel, r);
    }
}
