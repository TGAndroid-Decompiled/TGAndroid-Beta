package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class oee extends c4 {
    public static final Parcelable.Creator<oee> CREATOR = new yge((byte) 15);
    public final long a;
    public final vq5[] b;
    public final int c;
    public final boolean d;

    public oee(long j, vq5[] vq5VarArr, int i, boolean z) {
        this.a = j;
        this.b = vq5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        nlf.o(parcel, 3, this.b, i);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        nlf.s(parcel, r);
    }
}
