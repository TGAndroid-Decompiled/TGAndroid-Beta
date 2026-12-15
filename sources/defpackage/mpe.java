package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class mpe extends c4 {
    public static final Parcelable.Creator<mpe> CREATOR = new hee((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public mpe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.l(parcel, 3, this.b);
        m9f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        m9f.s(parcel, r);
    }
}
