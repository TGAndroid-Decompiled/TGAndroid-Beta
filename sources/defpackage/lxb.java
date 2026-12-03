package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class lxb extends c4 {
    public static final Parcelable.Creator<lxb> CREATOR = new yse((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        long j = this.a;
        v4f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        v4f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        v4f.s(parcel, r);
    }
}
