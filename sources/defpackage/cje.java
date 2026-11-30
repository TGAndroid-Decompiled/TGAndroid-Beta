package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class cje extends c4 {
    public static final Parcelable.Creator<cje> CREATOR = new w7e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public cje(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u2f.r(parcel, 20293);
        u2f.l(parcel, 2, this.a);
        u2f.l(parcel, 3, this.b);
        u2f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        u2f.s(parcel, r);
    }
}
