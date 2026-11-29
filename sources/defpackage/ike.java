package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ike extends c4 {
    public static final Parcelable.Creator<ike> CREATOR = new rpe((byte) 1);
    public final int a;
    public final boolean b;

    public ike(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.s(parcel, r);
    }
}
