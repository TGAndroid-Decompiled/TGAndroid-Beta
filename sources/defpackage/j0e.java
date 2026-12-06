package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class j0e extends c4 {
    public static final Parcelable.Creator<j0e> CREATOR = new u2e((byte) 15);
    public final long a;
    public final xi5[] b;
    public final int c;
    public final boolean d;

    public j0e(long j, xi5[] xi5VarArr, int i, boolean z) {
        this.a = j;
        this.b = xi5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        u6f.o(parcel, 3, this.b, i);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        u6f.s(parcel, r);
    }
}
