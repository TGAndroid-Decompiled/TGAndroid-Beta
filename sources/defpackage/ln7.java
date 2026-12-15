package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ln7 extends c4 {
    public static final Parcelable.Creator<ln7> CREATOR = new r37((byte) 29);
    public final boolean a;
    public final int b;

    public ln7(int i, boolean z) {
        this.a = z;
        this.b = i;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.q(parcel, 1, 4);
        parcel.writeInt(this.a ? 1 : 0);
        o9f.q(parcel, 2, 4);
        parcel.writeInt(this.b);
        o9f.s(parcel, r);
    }
}
