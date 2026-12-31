package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mg0 extends e4 {
    public static final Parcelable.Creator<mg0> CREATOR = new avh((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        double d = this.a;
        o8i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        o8i.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        o8i.s(parcel, r);
    }
}
