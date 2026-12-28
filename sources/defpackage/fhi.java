package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fhi extends c4 {
    public static final Parcelable.Creator<fhi> CREATOR = new d2i((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public fhi(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        wwh.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        wwh.s(parcel, r);
    }
}
