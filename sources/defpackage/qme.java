package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qme extends c4 {
    public static final Parcelable.Creator<qme> CREATOR = new sjh((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        long j = this.a;
        wwh.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        wwh.q(parcel, 3, 8);
        parcel.writeLong(j2);
        wwh.s(parcel, r);
    }
}
