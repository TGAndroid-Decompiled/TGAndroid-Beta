package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ked extends c4 {
    public static final Parcelable.Creator<ked> CREATOR = new ydd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public ked(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        q6f.l(parcel, 2, this.b);
        q6f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        q6f.s(parcel, r);
    }
}
