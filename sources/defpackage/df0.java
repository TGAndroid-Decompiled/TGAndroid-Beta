package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class df0 extends c4 {
    public static final Parcelable.Creator<df0> CREATOR = new ase((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        double d = this.a;
        y3f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        y3f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        y3f.s(parcel, r);
    }
}
