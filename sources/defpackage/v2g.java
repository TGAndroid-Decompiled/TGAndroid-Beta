package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v2g extends c4 {
    public static final Parcelable.Creator<v2g> CREATOR = new n1g((byte) 3);
    public final int a;
    public final rkf b;

    public v2g(int i, rkf rkfVar) {
        this.a = i;
        this.b = rkfVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.k(parcel, 3, this.b, i);
        g6h.s(parcel, r);
    }
}
