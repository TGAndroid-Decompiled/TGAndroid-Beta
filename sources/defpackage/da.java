package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class da extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final zi6 f = new zi6("AdBreakStatus", null);
    public static final Parcelable.Creator<da> CREATOR = new mtd((byte) 8);

    public da(long j, long j2, String str, String str2, long j3) {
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
        if (!(obj instanceof da)) {
            return false;
        }
        da daVar = (da) obj;
        if (this.a == daVar.a && this.b == daVar.b && we1.d(this.c, daVar.c) && we1.d(this.d, daVar.d) && this.e == daVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u6f.r(parcel, 20293);
        u6f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        u6f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        u6f.l(parcel, 4, this.c);
        u6f.l(parcel, 5, this.d);
        u6f.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        u6f.s(parcel, r);
    }
}
