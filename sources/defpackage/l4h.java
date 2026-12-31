package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class l4h extends e4 {
    public static final Parcelable.Creator<l4h> CREATOR = new d3h((byte) 3);
    public final int a;
    public final img b;

    public l4h(int i, img imgVar) {
        this.a = i;
        this.b = imgVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        o8i.k(parcel, 3, this.b, i);
        o8i.s(parcel, r);
    }
}
