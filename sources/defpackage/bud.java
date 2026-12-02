package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bud extends c4 {
    public static final Parcelable.Creator<bud> CREATOR = new srd((byte) 13);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public bud(int i, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        w4f.q(parcel, 2, 4);
        parcel.writeInt(this.b ? 1 : 0);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c ? 1 : 0);
        w4f.q(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        w4f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        w4f.s(parcel, r);
    }
}
