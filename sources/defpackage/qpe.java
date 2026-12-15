package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class qpe extends c4 {
    public static final Parcelable.Creator<qpe> CREATOR = new lee((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public qpe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 2, this.a);
        q9f.l(parcel, 3, this.b);
        q9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        q9f.s(parcel, r);
    }
}
