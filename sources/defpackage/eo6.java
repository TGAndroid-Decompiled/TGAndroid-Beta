package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eo6 extends c4 {
    public static final Parcelable.Creator<eo6> CREATOR = new mve((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        int i2 = this.a;
        r7f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        r7f.l(parcel, 3, this.b);
        double d = this.c;
        r7f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        r7f.l(parcel, 5, this.d);
        long j = this.e;
        r7f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        r7f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        r7f.s(parcel, r);
    }
}
