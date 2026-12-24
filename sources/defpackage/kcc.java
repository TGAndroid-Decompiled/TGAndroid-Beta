package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class kcc extends c4 {
    public static final Parcelable.Creator<kcc> CREATOR = new faf((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        long j = this.a;
        umf.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        umf.q(parcel, 3, 8);
        parcel.writeLong(j2);
        umf.s(parcel, r);
    }
}
