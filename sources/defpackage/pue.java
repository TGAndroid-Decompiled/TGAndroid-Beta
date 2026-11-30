package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pue extends c4 {
    public static final Parcelable.Creator<pue> CREATOR = new fpe((byte) 19);
    public final boolean a;

    public pue(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        a1f.s(parcel, r);
    }
}
