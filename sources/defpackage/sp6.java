package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sp6 extends c4 {
    public static final Parcelable.Creator<sp6> CREATOR = new t0f((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        int i2 = this.a;
        ucf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        ucf.l(parcel, 3, this.b);
        double d = this.c;
        ucf.q(parcel, 4, 8);
        parcel.writeDouble(d);
        ucf.l(parcel, 5, this.d);
        long j = this.e;
        ucf.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        ucf.q(parcel, 7, 4);
        parcel.writeInt(i3);
        ucf.s(parcel, r);
    }
}
