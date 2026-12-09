package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jfd extends c4 {
    public static final Parcelable.Creator<jfd> CREATOR = new xed((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public jfd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        r7f.l(parcel, 2, this.b);
        r7f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        r7f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        r7f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        r7f.s(parcel, r);
    }
}
