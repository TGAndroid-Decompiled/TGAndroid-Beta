package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rub extends c4 {
    public static final Parcelable.Creator<rub> CREATOR = new rpe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        long j = this.a;
        m1f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        m1f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        m1f.s(parcel, r);
    }
}
