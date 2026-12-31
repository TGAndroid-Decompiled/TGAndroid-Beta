package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cah extends e4 {
    public static final Parcelable.Creator<cah> CREATOR = new d3h((byte) 27);
    public final int a;
    public final kmh b;

    public cah(int i, kmh kmhVar) {
        this.a = i;
        this.b = kmhVar;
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
