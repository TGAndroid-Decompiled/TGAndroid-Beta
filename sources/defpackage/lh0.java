package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lh0 extends c4 {
    public static final Parcelable.Creator<lh0> CREATOR = new ltg((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        double d = this.a;
        g6h.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        g6h.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        g6h.s(parcel, r);
    }
}
