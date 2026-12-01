package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class twb extends c4 {
    public static final Parcelable.Creator<twb> CREATOR = new ase((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        long j = this.a;
        y3f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        y3f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        y3f.s(parcel, r);
    }
}
