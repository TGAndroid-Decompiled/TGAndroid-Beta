package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class rfh extends c4 {
    public static final Parcelable.Creator<rfh> CREATOR = new o4h((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public rfh(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.l(parcel, 2, this.a);
        n0i.l(parcel, 3, this.b);
        n0i.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        n0i.s(parcel, r);
    }
}
