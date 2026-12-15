package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class p1c extends c4 {
    public static final Parcelable.Creator<p1c> CREATOR = new xwe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        long j = this.a;
        c9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        c9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        c9f.s(parcel, r);
    }
}
