package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hyf extends c4 {
    public static final Parcelable.Creator<hyf> CREATOR = new ejf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public hyf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        ucf.s(parcel, r);
    }
}
