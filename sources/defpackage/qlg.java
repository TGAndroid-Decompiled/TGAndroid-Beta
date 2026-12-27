package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qlg extends c4 {
    public static final Parcelable.Creator<qlg> CREATOR = new mag((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public qlg(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 2, this.a);
        g6h.l(parcel, 3, this.b);
        g6h.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        g6h.s(parcel, r);
    }
}
