package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p5g extends c4 {
    public static final Parcelable.Creator<p5g> CREATOR = new n1g((byte) 12);
    public final int a;
    public final boolean b;

    public p5g(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.s(parcel, r);
    }
}
