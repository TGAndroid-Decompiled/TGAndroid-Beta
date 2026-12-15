package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ope extends c4 {
    public static final Parcelable.Creator<ope> CREATOR = new jee((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public ope(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o9f.r(parcel, 20293);
        o9f.l(parcel, 2, this.a);
        o9f.l(parcel, 3, this.b);
        o9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        o9f.s(parcel, r);
    }
}
