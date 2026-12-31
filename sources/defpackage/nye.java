package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class nye extends e4 {
    public static final Parcelable.Creator<nye> CREATOR = new avh((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        long j = this.a;
        o8i.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        o8i.q(parcel, 3, 8);
        parcel.writeLong(j2);
        o8i.s(parcel, r);
    }
}
