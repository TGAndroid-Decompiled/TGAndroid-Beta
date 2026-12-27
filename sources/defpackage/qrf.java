package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qrf extends c4 {
    public static final Parcelable.Creator<qrf> CREATOR = new klf((byte) 27);
    public final int a;

    public qrf(int i) {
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
