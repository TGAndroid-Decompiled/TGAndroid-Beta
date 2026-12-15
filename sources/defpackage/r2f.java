package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class r2f extends c4 {
    public static final Parcelable.Creator<r2f> CREATOR = new hxe((byte) 19);
    public final boolean a;

    public r2f(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.q(parcel, 2, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m9f.s(parcel, r);
    }
}
