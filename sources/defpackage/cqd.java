package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cqd extends c4 {
    public static final Parcelable.Creator<cqd> CREATOR = new vjd((byte) 27);
    public final int a;

    public cqd(int i) {
        this.a = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        y3f.s(parcel, r);
    }
}
