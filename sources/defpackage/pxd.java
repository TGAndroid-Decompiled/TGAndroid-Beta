package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class pxd extends c4 {
    public static final Parcelable.Creator<pxd> CREATOR = new zzd((byte) 15);
    public final long a;
    public final oh5[] b;
    public final int c;
    public final boolean d;

    public pxd(long j, oh5[] oh5VarArr, int i, boolean z) {
        this.a = j;
        this.b = oh5VarArr;
        this.d = z;
        if (z) {
            this.c = i;
        } else {
            this.c = -1;
        }
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        x3f.o(parcel, 3, this.b, i);
        x3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        x3f.q(parcel, 5, 4);
        parcel.writeInt(this.d ? 1 : 0);
        x3f.s(parcel, r);
    }
}
