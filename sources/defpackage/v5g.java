package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v5g extends c4 {
    public static final Parcelable.Creator<v5g> CREATOR = new n1g((byte) 20);
    public final int a;
    public final String b;

    public v5g(int i, String str) {
        this.a = i;
        this.b = str;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        g6h.l(parcel, 3, this.b);
        g6h.s(parcel, r);
    }
}
