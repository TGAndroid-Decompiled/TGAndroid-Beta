package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class su7 extends c4 {
    public static final Parcelable.Creator<su7> CREATOR = new vtd((byte) 5);
    public final int a;
    public final boolean b;

    public su7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.s(parcel, r);
    }
}
