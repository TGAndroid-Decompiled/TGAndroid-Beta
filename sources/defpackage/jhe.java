package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class jhe extends c4 {
    public static final Parcelable.Creator<jhe> CREATOR = new d6e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public jhe(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.l(parcel, 3, this.b);
        a1f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        a1f.s(parcel, r);
    }
}
