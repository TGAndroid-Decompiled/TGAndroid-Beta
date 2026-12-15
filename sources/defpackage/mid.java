package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mid extends c4 {
    public static final Parcelable.Creator<mid> CREATOR = new rgd((byte) 11);
    public final int a;
    public final bjd b;

    public mid(int i, bjd bjdVar) {
        this.a = i;
        this.b = bjdVar;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m9f.k(parcel, 2, this.b, i);
        m9f.s(parcel, r);
    }
}
