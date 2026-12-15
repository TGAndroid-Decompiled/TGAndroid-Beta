package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class n2f extends c4 {
    public static final Parcelable.Creator<n2f> CREATOR = new hxe((byte) 17);
    public Bundle a;
    public xb4[] b;
    public int c;
    public ov2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.b(parcel, 1, this.a);
        m9f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        m9f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        m9f.k(parcel, 4, this.d, i);
        m9f.s(parcel, r);
    }
}
