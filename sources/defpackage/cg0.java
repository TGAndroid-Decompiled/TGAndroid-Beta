package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new jxe((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        double d = this.a;
        o9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        o9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        o9f.s(parcel, r);
    }
}
