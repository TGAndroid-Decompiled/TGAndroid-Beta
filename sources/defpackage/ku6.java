package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ku6 extends c4 {
    public static final Parcelable.Creator<ku6> CREATOR = new s7f((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        int i2 = this.a;
        hkf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        hkf.l(parcel, 3, this.b);
        double d = this.c;
        hkf.q(parcel, 4, 8);
        parcel.writeDouble(d);
        hkf.l(parcel, 5, this.d);
        long j = this.e;
        hkf.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        hkf.q(parcel, 7, 4);
        parcel.writeInt(i3);
        hkf.s(parcel, r);
    }
}
