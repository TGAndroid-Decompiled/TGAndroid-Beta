package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class etg extends c4 {
    public static final Parcelable.Creator<etg> CREATOR = new pvg((byte) 15);
    public final long a;
    public final el5[] b;
    public final int c;
    public final boolean d;

    public etg(long j, el5[] el5VarArr, int i, boolean z) {
        this.a = j;
        this.b = el5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        n0i.o(parcel, 3, this.b, i);
        n0i.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        n0i.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        n0i.s(parcel, r);
    }
}
