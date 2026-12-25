package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class b1f extends c4 {
    public static final Parcelable.Creator<b1f> CREATOR = new xpe((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public b1f(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.l(parcel, 3, this.b);
        nlf.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        nlf.s(parcel, r);
    }
}
