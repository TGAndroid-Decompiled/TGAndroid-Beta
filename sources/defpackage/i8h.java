package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i8h extends c4 {
    public static final Parcelable.Creator<i8h> CREATOR = new vbh((byte) 3);
    public final int a;

    public i8h(int i) {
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
