package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t2f extends c4 {
    public static final Parcelable.Creator<t2f> CREATOR = new jxe((byte) 19);
    public final boolean a;

    public t2f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o9f.s(parcel, r);
    }
}
