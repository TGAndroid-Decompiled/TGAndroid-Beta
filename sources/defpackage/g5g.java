package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class g5g extends c4 {
    public static final Parcelable.Creator<g5g> CREATOR = new l3g((byte) 11);
    public final int a;
    public final v5g b;

    public g5g(int i, v5g v5gVar) {
        this.a = i;
        this.b = v5gVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.k(parcel, 2, this.b, i);
        wwh.s(parcel, r);
    }
}
