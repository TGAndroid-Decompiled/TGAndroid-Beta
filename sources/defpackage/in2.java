package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class in2 extends c4 {
    public static final Parcelable.Creator<in2> CREATOR = new a61((byte) 9);
    public final boolean a;

    public in2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        g6h.s(parcel, r);
    }
}
