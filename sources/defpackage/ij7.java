package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ij7 extends c4 {
    public static final Parcelable.Creator<ij7> CREATOR = new had((byte) 5);
    public final int a;
    public final boolean b;

    public ij7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u2f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        u2f.s(parcel, r);
    }
}
