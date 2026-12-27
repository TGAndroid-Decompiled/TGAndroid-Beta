package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ovd extends c4 {
    public static final Parcelable.Creator<ovd> CREATOR = new ltg((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        long j = this.a;
        g6h.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        g6h.q(parcel, 3, 8);
        parcel.writeLong(j2);
        g6h.s(parcel, r);
    }
}
