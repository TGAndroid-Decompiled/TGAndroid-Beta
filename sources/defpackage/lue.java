package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
public final class lue extends c4 {
    public static final Parcelable.Creator<lue> CREATOR = new fpe((byte) 17);
    public Bundle a;
    public j94[] b;
    public int c;
    public ht2 d;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.b(parcel, 1, this.a);
        a1f.o(parcel, 2, this.b, i);
        int i2 = this.c;
        a1f.q(parcel, 3, 4);
        parcel.writeInt(i2);
        a1f.k(parcel, 4, this.d, i);
        a1f.s(parcel, r);
    }
}
