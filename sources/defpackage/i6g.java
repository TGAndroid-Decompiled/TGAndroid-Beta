package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i6g extends c4 {
    public static final Parcelable.Creator<i6g> CREATOR = new grf((byte) 27);
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final long e;

    public i6g(int i, int i2, int i3, long j, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        nlf.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        nlf.q(parcel, 5, 8);
        parcel.writeLong(this.e);
        nlf.s(parcel, r);
    }
}
