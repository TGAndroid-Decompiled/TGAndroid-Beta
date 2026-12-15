package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bp6 extends c4 {
    public static final Parcelable.Creator<bp6> CREATOR = new hxe((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        int i2 = this.a;
        m9f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        m9f.l(parcel, 3, this.b);
        double d = this.c;
        m9f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        m9f.l(parcel, 5, this.d);
        long j = this.e;
        m9f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        m9f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        m9f.s(parcel, r);
    }
}
