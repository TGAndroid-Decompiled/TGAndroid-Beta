package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class gnh extends e4 {
    public static final Parcelable.Creator<gnh> CREATOR = new cch((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public gnh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = o8i.r(parcel, 20293);
        o8i.l(parcel, 2, this.a);
        o8i.l(parcel, 3, this.b);
        o8i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        o8i.s(parcel, r);
    }
}
