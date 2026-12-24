package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class lff extends c4 {
    public static final Parcelable.Creator<lff> CREATOR = new faf((byte) 17);
    public Bundle a;
    public pg4[] b;
    public int c;
    public xx2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.b(parcel, 1, this.a);
        umf.o(parcel, 2, this.b, i);
        int i2 = this.c;
        umf.q(parcel, 3, 4);
        parcel.writeInt(i2);
        umf.k(parcel, 4, this.d, i);
        umf.s(parcel, r);
    }
}
