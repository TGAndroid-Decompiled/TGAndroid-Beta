package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pff extends c4 {
    public static final Parcelable.Creator<pff> CREATOR = new faf((byte) 19);
    public final boolean a;

    public pff(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        umf.s(parcel, r);
    }
}
