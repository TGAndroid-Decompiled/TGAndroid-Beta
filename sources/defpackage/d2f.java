package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class d2f extends c4 {
    public static final Parcelable.Creator<d2f> CREATOR = new xwe((byte) 17);
    public Bundle a;
    public vb4[] b;
    public int c;
    public ov2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.b(parcel, 1, this.a);
        c9f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        c9f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        c9f.k(parcel, 4, this.d, i);
        c9f.s(parcel, r);
    }
}
