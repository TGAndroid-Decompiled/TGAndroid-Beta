package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class fke extends c4 {
    public static final Parcelable.Creator<fke> CREATOR = new a9e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public fke(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = y3f.r(parcel, 20293);
        y3f.l(parcel, 2, this.a);
        y3f.l(parcel, 3, this.b);
        y3f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        y3f.s(parcel, r);
    }
}
