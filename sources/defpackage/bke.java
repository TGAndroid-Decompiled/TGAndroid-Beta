package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class bke extends c4 {
    public static final Parcelable.Creator<bke> CREATOR = new w8e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public bke(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.l(parcel, 3, this.b);
        u3f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        u3f.s(parcel, r);
    }
}
