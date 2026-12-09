package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class t0f extends c4 {
    public static final Parcelable.Creator<t0f> CREATOR = new mve((byte) 17);
    public Bundle a;
    public ib4[] b;
    public int c;
    public dv2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.b(parcel, 1, this.a);
        r7f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        r7f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        r7f.k(parcel, 4, this.d, i);
        r7f.s(parcel, r);
    }
}
