package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ong extends c4 {
    public static final Parcelable.Creator<ong> CREATOR = new mag((byte) 18);
    public final int a;

    public ong(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.s(parcel, r);
    }
}
