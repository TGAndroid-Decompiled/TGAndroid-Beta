package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class ba extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final ji6 f = new ji6("AdBreakStatus", null);
    public static final Parcelable.Creator<ba> CREATOR = new srd((byte) 8);

    public ba(long j, long j2, String str, String str2, long j3) {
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
        if (!(obj instanceof ba)) {
            return false;
        }
        ba baVar = (ba) obj;
        if (this.a == baVar.a && this.b == baVar.b && qe1.d(this.c, baVar.c) && qe1.d(this.d, baVar.d) && this.e == baVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        w4f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        w4f.l(parcel, 4, this.c);
        w4f.l(parcel, 5, this.d);
        w4f.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        w4f.s(parcel, r);
    }
}
