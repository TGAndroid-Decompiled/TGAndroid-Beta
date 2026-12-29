package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class sg0 extends c4 {
    public static final Parcelable.Creator<sg0> CREATOR = new mnh((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        double d = this.a;
        n0i.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        n0i.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        n0i.s(parcel, r);
    }
}
