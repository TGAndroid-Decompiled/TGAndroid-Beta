package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class t3h extends c4 {
    public static final Parcelable.Creator<t3h> CREATOR = new ltg((byte) 5);
    public int a;
    public boolean b;

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        int i2 = this.a;
        g6h.q(parcel, 2, 4);
        parcel.writeInt(i2);
        boolean z = this.b;
        g6h.q(parcel, 3, 4);
        parcel.writeInt(z ? 1 : 0);
        g6h.s(parcel, r);
    }
}
