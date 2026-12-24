package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ea extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final sr6 f = new sr6("AdBreakStatus", null);
    public static final Parcelable.Creator<ea> CREATOR = new z8e((byte) 8);

    public ea(long j, long j2, String str, String str2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ea)) {
            return false;
        }
        ea eaVar = (ea) obj;
        if (this.a == eaVar.a && this.b == eaVar.b && vg1.d(this.c, eaVar.c) && vg1.d(this.d, eaVar.d) && this.e == eaVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        umf.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        umf.l(parcel, 4, this.c);
        umf.l(parcel, 5, this.d);
        umf.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        umf.s(parcel, r);
    }
}
