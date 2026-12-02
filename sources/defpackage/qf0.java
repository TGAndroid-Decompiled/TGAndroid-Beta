package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qf0 extends c4 {
    public static final Parcelable.Creator<qf0> CREATOR = new zse((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        double d = this.a;
        w4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        w4f.s(parcel, r);
    }
}
