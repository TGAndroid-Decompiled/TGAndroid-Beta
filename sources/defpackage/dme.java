package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class dme extends c4 {
    public static final Parcelable.Creator<dme> CREATOR = new y9e((byte) 17);
    public final int a;
    public final s0e b;

    public dme(int i, s0e s0eVar) {
        this.a = i;
        this.b = s0eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        v4f.k(parcel, 3, this.b, i);
        v4f.s(parcel, r);
    }
}
