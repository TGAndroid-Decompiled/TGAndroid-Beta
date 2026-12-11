package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class v0e extends c4 {
    public static final Parcelable.Creator<v0e> CREATOR = new g3e((byte) 15);
    public final long a;
    public final ak5[] b;
    public final int c;
    public final boolean d;

    public v0e(long j, ak5[] ak5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ak5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = i7f.r(parcel, 20293);
        i7f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        i7f.o(parcel, 3, this.b, i);
        i7f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        i7f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        i7f.s(parcel, r);
    }
}
