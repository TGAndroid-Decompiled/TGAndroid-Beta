package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tm6 extends c4 {
    public static final Parcelable.Creator<tm6> CREATOR = new oue((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        int i2 = this.a;
        q6f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        q6f.l(parcel, 3, this.b);
        double d = this.c;
        q6f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        q6f.l(parcel, 5, this.d);
        long j = this.e;
        q6f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        q6f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        q6f.s(parcel, r);
    }
}
