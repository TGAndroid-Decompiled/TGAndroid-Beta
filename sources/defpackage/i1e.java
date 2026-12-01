package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class i1e extends c4 {
    public static final Parcelable.Creator<i1e> CREATOR = new a0e((byte) 3);
    public final int a;
    public final bjd b;

    public i1e(int i, bjd bjdVar) {
        this.a = i;
        this.b = bjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.k(parcel, 3, this.b, i);
        y3f.s(parcel, r);
    }
}
