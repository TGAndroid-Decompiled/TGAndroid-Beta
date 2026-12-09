package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bg0 extends c4 {
    public static final Parcelable.Creator<bg0> CREATOR = new mve((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        double d = this.a;
        r7f.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        r7f.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        r7f.s(parcel, r);
    }
}
