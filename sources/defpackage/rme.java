package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rme extends c4 {
    public static final Parcelable.Creator<rme> CREATOR = new ase((byte) 1);
    public final int a;
    public final boolean b;

    public rme(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        y3f.s(parcel, r);
    }
}
