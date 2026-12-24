package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class k2f extends c4 {
    public static final Parcelable.Creator<k2f> CREATOR = new gre((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public k2f(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.l(parcel, 3, this.b);
        umf.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        umf.s(parcel, r);
    }
}
