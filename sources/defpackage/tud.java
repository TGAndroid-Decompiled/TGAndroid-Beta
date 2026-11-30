package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class tud extends c4 {
    public static final Parcelable.Creator<tud> CREATOR = new exd((byte) 15);
    public final long a;
    public final mf5[] b;
    public final int c;
    public final boolean d;

    public tud(long j, mf5[] mf5VarArr, int i, boolean z) {
        this.a = j;
        this.b = mf5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        a1f.o(parcel, 3, this.b, i);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        a1f.s(parcel, r);
    }
}
