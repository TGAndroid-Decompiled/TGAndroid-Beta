package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mpf extends c4 {
    public static final Parcelable.Creator<mpf> CREATOR = new kaf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public mpf(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        x3f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        x3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        x3f.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        x3f.s(parcel, r);
    }
}
