package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bk2 extends c4 {
    public static final Parcelable.Creator<bk2> CREATOR = new g41((byte) 8);
    public final boolean a;

    public bk2(boolean z) {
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
