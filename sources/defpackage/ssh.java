package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class ssh extends c4 {
    public static final Parcelable.Creator<ssh> CREATOR = new mnh((byte) 17);
    public Bundle a;
    public tc4[] b;
    public int c;
    public yu2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.b(parcel, 1, this.a);
        n0i.o(parcel, 2, this.b, i);
        int i2 = this.c;
        n0i.q(parcel, 3, 4);
        parcel.writeInt(i2);
        n0i.k(parcel, 4, this.d, i);
        n0i.s(parcel, r);
    }
}
