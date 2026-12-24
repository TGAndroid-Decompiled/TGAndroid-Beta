package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pje extends c4 {
    public static final Parcelable.Creator<pje> CREATOR = new hie((byte) 3);
    public final int a;
    public final k1e b;

    public pje(int i, k1e k1eVar) {
        this.a = i;
        this.b = k1eVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        umf.k(parcel, 3, this.b, i);
        umf.s(parcel, r);
    }
}
