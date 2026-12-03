package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rf0 extends c4 {
    public static final Parcelable.Creator<rf0> CREATOR = new yse((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        double d = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        v4f.s(parcel, r);
    }
}
