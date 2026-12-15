package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class a2c extends c4 {
    public static final Parcelable.Creator<a2c> CREATOR = new lxe((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        long j = this.a;
        q9f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        q9f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        q9f.s(parcel, r);
    }
}
