package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uj8 extends c4 {
    public static final Parcelable.Creator<uj8> CREATOR = new zgf((byte) 13);
    public int a;
    public String b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
