package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kh0 extends c4 {
    public static final Parcelable.Creator<kh0> CREATOR = new mag((byte) 9);
    public int a;
    public String b;
    public String c;
    public String d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 3, this.b);
        g6h.l(parcel, 4, this.c);
        g6h.l(parcel, 5, this.d);
        g6h.s(parcel, r);
    }
}
