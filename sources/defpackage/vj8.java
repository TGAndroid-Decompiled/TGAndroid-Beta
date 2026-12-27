package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class vj8 extends c4 {
    public static final Parcelable.Creator<vj8> CREATOR = new zgf((byte) 15);
    public int a;
    public Bundle b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        g6h.b(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
