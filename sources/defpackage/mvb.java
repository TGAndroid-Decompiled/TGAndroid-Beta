package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mvb extends c4 {
    public static final Parcelable.Creator<mvb> CREATOR = new xqe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        long j = this.a;
        u2f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        u2f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        u2f.s(parcel, r);
    }
}
