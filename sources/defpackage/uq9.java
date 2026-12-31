package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class uq9 extends e4 {
    public static final Parcelable.Creator<uq9> CREATOR = new pig((byte) 17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public uq9(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        o8i.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        o8i.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        o8i.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        o8i.s(parcel, r);
    }
}
