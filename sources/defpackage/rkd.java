package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rkd extends c4 {
    public static final Parcelable.Creator<rkd> CREATOR = new fkd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public rkd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = ucf.r(parcel, 20293);
        ucf.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        ucf.l(parcel, 2, this.b);
        ucf.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        ucf.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        ucf.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        ucf.s(parcel, r);
    }
}
