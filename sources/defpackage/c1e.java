package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class c1e extends c4 {
    public static final Parcelable.Creator<c1e> CREATOR = new n3e((byte) 15);
    public final long a;
    public final bk5[] b;
    public final int c;
    public final boolean d;

    public c1e(long j, bk5[] bk5VarArr, int i, boolean z) {
        this.a = j;
        this.b = bk5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        r7f.o(parcel, 3, this.b, i);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        r7f.s(parcel, r);
    }
}
