package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class hk2 extends c4 {
    public static final Parcelable.Creator<hk2> CREATOR = new g41((byte) 9);
    public final boolean a;

    public hk2(boolean z) {
        this.a = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        m1f.s(parcel, r);
    }
}
