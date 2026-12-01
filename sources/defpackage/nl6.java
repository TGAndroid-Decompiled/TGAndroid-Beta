package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nl6 extends c4 {
    public static final Parcelable.Creator<nl6> CREATOR = new wre((byte) 3);
    public int a;
    public String b;
    public double c;
    public String d;
    public long e;
    public int f;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        int i2 = this.a;
        u3f.q(parcel, 2, 4);
        parcel.writeInt(i2);
        u3f.l(parcel, 3, this.b);
        double d = this.c;
        u3f.q(parcel, 4, 8);
        parcel.writeDouble(d);
        u3f.l(parcel, 5, this.d);
        long j = this.e;
        u3f.q(parcel, 6, 8);
        parcel.writeLong(j);
        int i3 = this.f;
        u3f.q(parcel, 7, 4);
        parcel.writeInt(i3);
        u3f.s(parcel, r);
    }
}
