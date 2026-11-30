package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class smf extends c4 {
    public static final Parcelable.Creator<smf> CREATOR = new q7f((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public smf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        a1f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        a1f.s(parcel, r);
    }
}
