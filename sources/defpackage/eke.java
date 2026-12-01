package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
public final class eke extends c4 {
    public static final Parcelable.Creator<eke> CREATOR = new z8e((byte) 15);
    public final String a;
    public final String b;
    public final long c;

    public eke(long j, String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.l(parcel, 2, this.a);
        x3f.l(parcel, 3, this.b);
        x3f.q(parcel, 4, 8);
        parcel.writeLong(this.c);
        x3f.s(parcel, r);
    }
}
