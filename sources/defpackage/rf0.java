package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rf0 extends c4 {
    public static final Parcelable.Creator<rf0> CREATOR = new oue((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        double d = this.a;
        q6f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        q6f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        q6f.s(parcel, r);
    }
}
