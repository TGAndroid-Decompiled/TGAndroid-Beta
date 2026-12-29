package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ca extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final zl6 f = new zl6("AdBreakStatus", null);
    public static final Parcelable.Creator<ca> CREATOR = new img((byte) 8);

    public ca(long j, long j2, String str, String str2, long j3) {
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
        if (!(obj instanceof ca)) {
            return false;
        }
        ca caVar = (ca) obj;
        if (this.a == caVar.a && this.b == caVar.b && hf1.d(this.c, caVar.c) && hf1.d(this.d, caVar.d) && this.e == caVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = n0i.r(parcel, 20293);
        n0i.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        n0i.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        n0i.l(parcel, 4, this.c);
        n0i.l(parcel, 5, this.d);
        n0i.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        n0i.s(parcel, r);
    }
}
