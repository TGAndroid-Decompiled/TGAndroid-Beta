package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class ele extends c4 {
    public static final Parcelable.Creator<ele> CREATOR = new z9e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public ele(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 2, this.a);
        w4f.l(parcel, 3, this.b);
        w4f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        w4f.s(parcel, r);
    }
}
