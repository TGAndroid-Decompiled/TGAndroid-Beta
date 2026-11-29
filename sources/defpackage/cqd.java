package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cqd extends c4 {
    public static final Parcelable.Creator<cqd> CREATOR = new iod((byte) 10);
    public final int a;

    public cqd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.s(parcel, r);
    }
}
