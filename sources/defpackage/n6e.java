package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class n6e extends c4 {
    public static final Parcelable.Creator<n6e> CREATOR = new zgf((byte) 25);
    public int a;
    public String b;
    public String c;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 1, 4);
        parcel.writeInt(i2);
        g6h.l(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        g6h.s(parcel, r);
    }
}
