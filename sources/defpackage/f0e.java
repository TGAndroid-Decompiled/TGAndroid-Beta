package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class f0e extends c4 {
    public static final Parcelable.Creator<f0e> CREATOR = new p2e((byte) 15);
    public final long a;
    public final ri5[] b;
    public final int c;
    public final boolean d;

    public f0e(long j, ri5[] ri5VarArr, int i, boolean z) {
        this.a = j;
        this.b = ri5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        q6f.o(parcel, 3, this.b, i);
        q6f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        q6f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        q6f.s(parcel, r);
    }
}
