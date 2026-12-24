package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ih0 extends c4 {
    public static final Parcelable.Creator<ih0> CREATOR = new sxd((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        int i2 = this.a;
        umf.q(parcel, 2, 4);
        parcel.writeInt(i2);
        umf.m(parcel, 3, this.b);
        umf.s(parcel, r);
    }
}
