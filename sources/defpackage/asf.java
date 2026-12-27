package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class asf extends c4 {
    public static final Parcelable.Creator<asf> CREATOR = new gsf((byte) 0);
    public final int a;

    public asf(int i) {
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
