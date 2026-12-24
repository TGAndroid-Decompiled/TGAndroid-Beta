package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class o4a extends c4 {
    public static final Parcelable.Creator<o4a> CREATOR = new sxd((byte) 17);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final int e;

    public o4a(int i, int i2, int i3, boolean z, boolean z2) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = i2;
        this.e = i3;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        umf.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        umf.q(parcel, 5, 4);
        parcel.writeInt(this.e);
        umf.s(parcel, r);
    }
}
