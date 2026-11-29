package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bj7 extends c4 {
    public static final Parcelable.Creator<bj7> CREATOR = new b9d((byte) 5);
    public final int a;
    public final boolean b;

    public bj7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.s(parcel, r);
    }
}
