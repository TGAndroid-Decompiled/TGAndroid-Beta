package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class d0c extends c4 {
    public static final Parcelable.Creator<d0c> CREATOR = new mve((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        long j = this.a;
        r7f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        r7f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        r7f.s(parcel, r);
    }
}
