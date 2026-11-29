package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tf0 extends c4 {
    public static final Parcelable.Creator<tf0> CREATOR = new rpe((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        double d = this.a;
        m1f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        m1f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        m1f.s(parcel, r);
    }
}
