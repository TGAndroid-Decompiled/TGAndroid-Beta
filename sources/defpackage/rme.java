package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rme extends c4 {
    public static final Parcelable.Creator<rme> CREATOR = new rfe((byte) 27);
    public final int a;
    public final aze b;

    public rme(int i, aze azeVar) {
        this.a = i;
        this.b = azeVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        hkf.k(parcel, 3, this.b, i);
        hkf.s(parcel, r);
    }
}
