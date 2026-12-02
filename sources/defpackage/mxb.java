package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mxb extends c4 {
    public static final Parcelable.Creator<mxb> CREATOR = new zse((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        long j = this.a;
        w4f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        w4f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        w4f.s(parcel, r);
    }
}
