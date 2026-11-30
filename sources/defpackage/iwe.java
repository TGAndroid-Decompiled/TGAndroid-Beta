package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class iwe extends c4 {
    public static final Parcelable.Creator<iwe> CREATOR = new xqe((byte) 19);
    public final boolean a;

    public iwe(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        u2f.s(parcel, r);
    }
}
