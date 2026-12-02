package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cl7 extends c4 {
    public static final Parcelable.Creator<cl7> CREATOR = new kcd((byte) 5);
    public final int a;
    public final boolean b;

    public cl7(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.s(parcel, r);
    }
}
