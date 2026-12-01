package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qxd extends c4 {
    public static final Parcelable.Creator<qxd> CREATOR = new a0e((byte) 15);
    public final long a;
    public final nh5[] b;
    public final int c;
    public final boolean d;

    public qxd(long j, nh5[] nh5VarArr, int i, boolean z) {
        this.a = j;
        this.b = nh5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        y3f.o(parcel, 3, this.b, i);
        y3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        y3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        y3f.s(parcel, r);
    }
}
