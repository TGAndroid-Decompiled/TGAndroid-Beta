package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ln7 extends c4 {
    public static final Parcelable.Creator<ln7> CREATOR = new l3g((byte) 5);
    public final int a;
    public final boolean b;

    public ln7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        wwh.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        wwh.s(parcel, r);
    }
}
