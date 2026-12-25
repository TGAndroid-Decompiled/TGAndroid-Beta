package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oh0 extends c4 {
    public static final Parcelable.Creator<oh0> CREATOR = new w8f((byte) 9);
    public double a;
    public double b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        double d = this.a;
        nlf.q(parcel, 2, 8);
        parcel.writeDouble(d);
        double d2 = this.b;
        nlf.q(parcel, 3, 8);
        parcel.writeDouble(d2);
        nlf.s(parcel, r);
    }
}
