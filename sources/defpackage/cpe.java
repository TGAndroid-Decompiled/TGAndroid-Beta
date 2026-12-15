package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cpe extends c4 {
    public static final Parcelable.Creator<cpe> CREATOR = new xde((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public cpe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 2, this.a);
        c9f.l(parcel, 3, this.b);
        c9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        c9f.s(parcel, r);
    }
}
