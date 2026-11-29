package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class s1e extends c4 {
    public static final Parcelable.Creator<s1e> CREATOR = new rxd((byte) 12);
    public final int a;
    public final boolean b;

    public s1e(int i, boolean z) {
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
