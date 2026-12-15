package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cg0 extends c4 {
    public static final Parcelable.Creator<cg0> CREATOR = new xwe((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        double d = this.a;
        c9f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        c9f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        c9f.s(parcel, r);
    }
}
