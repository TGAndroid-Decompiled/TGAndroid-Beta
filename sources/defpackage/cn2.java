package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cn2 extends c4 {
    public static final Parcelable.Creator<cn2> CREATOR = new a61((byte) 8);
    public final boolean a;

    public cn2(boolean z) {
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
