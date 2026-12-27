package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qh0 extends c4 {
    public static final Parcelable.Creator<qh0> CREATOR = new ltg((byte) 27);
    public String a;
    public String b;
    public int c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        int i2 = this.c;
        g6h.q(parcel, 4, 4);
        parcel.writeInt(i2);
        g6h.s(parcel, r);
    }
}
