package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class czb extends c4 {
    public static final Parcelable.Creator<czb> CREATOR = new oue((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        long j = this.a;
        q6f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        q6f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        q6f.s(parcel, r);
    }
}
