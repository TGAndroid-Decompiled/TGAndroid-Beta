package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qmg extends c4 {
    public static final Parcelable.Creator<qmg> CREATOR = new mag((byte) 17);
    public final int a;
    public final g1g b;

    public qmg(int i, g1g g1gVar) {
        this.a = i;
        this.b = g1gVar;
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
