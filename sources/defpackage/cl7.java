package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cl7 extends c4 {
    public static final Parcelable.Creator<cl7> CREATOR = new jcd((byte) 5);
    public final int a;
    public final boolean b;

    public cl7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        v4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        v4f.s(parcel, r);
    }
}
