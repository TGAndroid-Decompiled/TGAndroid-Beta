package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class r2f extends c4 {
    public static final Parcelable.Creator<r2f> CREATOR = new lxe((byte) 17);
    public Bundle a;
    public yb4[] b;
    public int c;
    public ov2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.b(parcel, 1, this.a);
        q9f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        q9f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        q9f.k(parcel, 4, this.d, i);
        q9f.s(parcel, r);
    }
}
