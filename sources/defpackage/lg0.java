package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lg0 extends e4 {
    public static final Parcelable.Creator<lg0> CREATOR = new cch((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        int i2 = this.a;
        o8i.q(parcel, 2, 4);
        parcel.writeInt(i2);
        o8i.l(parcel, 3, this.b);
        o8i.l(parcel, 4, this.c);
        o8i.l(parcel, 5, this.d);
        o8i.s(parcel, r);
    }
}
