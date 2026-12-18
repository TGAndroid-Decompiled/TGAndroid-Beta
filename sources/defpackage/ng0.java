package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ng0 extends c4 {
    public static final Parcelable.Creator<ng0> CREATOR = new s7f((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        double d = this.a;
        hkf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        hkf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        hkf.s(parcel, r);
    }
}
