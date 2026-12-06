package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qed extends c4 {
    public static final Parcelable.Creator<qed> CREATOR = new eed((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public qed(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        u6f.l(parcel, 2, this.b);
        u6f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        u6f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        u6f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        u6f.s(parcel, r);
    }
}
