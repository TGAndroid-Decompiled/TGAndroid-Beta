package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class h6h extends e4 {
    public static final Parcelable.Creator<h6h> CREATOR = new d3h((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public h6h(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.s(parcel, r);
    }
}
