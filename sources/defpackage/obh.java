package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class obh extends c4 {
    public static final Parcelable.Creator<obh> CREATOR = new u0h((byte) 14);
    public final int a;
    public final tgg b;

    public obh(int i, tgg tggVar) {
        this.a = i;
        this.b = tggVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 3, this.b, i);
        wwh.s(parcel, r);
    }
}
