package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ugd extends c4 {
    public static final Parcelable.Creator<ugd> CREATOR = new igd((byte) 4);
    public final int a;
    public final String b;
    public final long c;
    public final int d;
    public final boolean e;

    public ugd(int i, int i2, long j, String str, boolean z) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = i2;
        this.e = z;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.q(parcel, 1, 4);
        parcel.writeInt(this.a);
        c9f.l(parcel, 2, this.b);
        c9f.q(parcel, 3, 8);
        parcel.writeLong(this.c);
        c9f.q(parcel, 4, 4);
        parcel.writeInt(this.d);
        c9f.q(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        c9f.s(parcel, r);
    }
}
