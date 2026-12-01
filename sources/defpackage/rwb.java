package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rwb extends c4 {
    public static final Parcelable.Creator<rwb> CREATOR = new zre((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        long j = this.a;
        x3f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        x3f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        x3f.s(parcel, r);
    }
}
