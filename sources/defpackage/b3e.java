package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b3e extends c4 {
    public static final Parcelable.Creator<b3e> CREATOR = new m5e((byte) 15);
    public final long a;
    public final al5[] b;
    public final int c;
    public final boolean d;

    public b3e(long j, al5[] al5VarArr, int i, boolean z) {
        this.a = j;
        this.b = al5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        q9f.o(parcel, 3, this.b, i);
        q9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q9f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q9f.s(parcel, r);
    }
}
