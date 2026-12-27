package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fh0 extends c4 {
    public static final Parcelable.Creator<fh0> CREATOR = new zgf((byte) 0);
    public int a;
    public String[] b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.m(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
