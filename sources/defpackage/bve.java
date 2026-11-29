package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bve extends c4 {
    public static final Parcelable.Creator<bve> CREATOR = new rpe((byte) 19);
    public final boolean a;

    public bve(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.s(parcel, r);
    }
}
