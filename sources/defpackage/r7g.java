package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r7g extends c4 {
    public static final Parcelable.Creator<r7g> CREATOR = new psf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public r7g(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        umf.s(parcel, r);
    }
}
