package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ou7 extends c4 {
    public static final Parcelable.Creator<ou7> CREATOR = new bdf((byte) 5);
    public final int a;
    public final boolean b;

    public ou7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        g6h.s(parcel, r);
    }
}
