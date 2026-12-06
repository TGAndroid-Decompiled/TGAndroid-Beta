package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jzb extends c4 {
    public static final Parcelable.Creator<jzb> CREATOR = new tue((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        long j = this.a;
        u6f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        u6f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        u6f.s(parcel, r);
    }
}
