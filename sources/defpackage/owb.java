package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class owb extends c4 {
    public static final Parcelable.Creator<owb> CREATOR = new wre((byte) 23);
    public long a;
    public long b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        long j = this.a;
        u3f.q(parcel, 2, 8);
        parcel.writeLong(j);
        long j2 = this.b;
        u3f.q(parcel, 3, 8);
        parcel.writeLong(j2);
        u3f.s(parcel, r);
    }
}
