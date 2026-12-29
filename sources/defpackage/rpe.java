package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rpe extends c4 {
    public static final Parcelable.Creator<rpe> CREATOR = new mnh((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        long j = this.a;
        n0i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        n0i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        n0i.s(parcel, r);
    }
}
