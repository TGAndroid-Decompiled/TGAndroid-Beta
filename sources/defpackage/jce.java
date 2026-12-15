package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jce extends c4 {
    public static final Parcelable.Creator<jce> CREATOR = new k5e((byte) 27);
    public final int a;
    public final soe b;

    public jce(int i, soe soeVar) {
        this.a = i;
        this.b = soeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o9f.k(parcel, 3, this.b, i);
        o9f.s(parcel, r);
    }
}
