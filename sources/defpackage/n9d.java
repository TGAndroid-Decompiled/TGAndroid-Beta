package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n9d extends c4 {
    public static final Parcelable.Creator<n9d> CREATOR = new b9d((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public n9d(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.l(parcel, 2, this.b);
        m1f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        m1f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        m1f.s(parcel, r);
    }
}
