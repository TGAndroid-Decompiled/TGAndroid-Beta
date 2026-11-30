package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fub extends c4 {
    public static final Parcelable.Creator<fub> CREATOR = new fpe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        long j = this.a;
        a1f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        a1f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        a1f.s(parcel, r);
    }
}
