package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class u0e extends c4 {
    public static final Parcelable.Creator<u0e> CREATOR = new rxd((byte) 11);
    public final int a;
    public final boolean b;
    public final boolean c;

    public u0e(int i, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.q(parcel, 2, 4);
        parcel.writeInt(this.a);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.b ? 1 : 0);
        m1f.q(parcel, 4, 4);
        parcel.writeInt(this.c ? 1 : 0);
        m1f.s(parcel, r);
    }
}
