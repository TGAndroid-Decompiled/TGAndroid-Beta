package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b9d extends c4 {
    public static final Parcelable.Creator<b9d> CREATOR = new p8d((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public b9d(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.l(parcel, 2, this.b);
        a1f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        a1f.s(parcel, r);
    }
}
