package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ryg extends c4 {
    public static final Parcelable.Creator<ryg> CREATOR = new ltg((byte) 17);
    public Bundle a;
    public ig4[] b;
    public int c;
    public px2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.b(parcel, 1, this.a);
        g6h.o(parcel, 2, this.b, i);
        int i2 = this.c;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(i2);
        g6h.k(parcel, 4, this.d, i);
        g6h.s(parcel, r);
    }
}
