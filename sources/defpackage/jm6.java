package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jm6 extends c4 {
    public static final Parcelable.Creator<jm6> CREATOR = new yse((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        int i2 = this.a;
        v4f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        v4f.l(parcel, 3, this.b);
        double d = this.c;
        v4f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        v4f.l(parcel, 5, this.d);
        long j = this.e;
        v4f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        v4f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        v4f.s(parcel, r);
    }
}
