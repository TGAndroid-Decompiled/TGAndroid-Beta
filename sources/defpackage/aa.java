package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class aa extends c4 {
    public final long a;
    public final long b;
    public final String c;
    public final String d;
    public final long e;
    public static final ph6 f = new ph6("AdBreakStatus", null);
    public static final Parcelable.Creator<aa> CREATOR = new rqd((byte) 8);

    public aa(long j, long j2, String str, String str2, long j3) {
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
        if (!(obj instanceof aa)) {
            return false;
        }
        aa aaVar = (aa) obj;
        if (this.a == aaVar.a && this.b == aaVar.b && ee1.d(this.c, aaVar.c) && ee1.d(this.d, aaVar.d) && this.e == aaVar.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), this.c, this.d, Long.valueOf(this.e)});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = x3f.r(parcel, 20293);
        x3f.q(parcel, 2, 8);
        parcel.writeLong(this.a);
        x3f.q(parcel, 3, 8);
        parcel.writeLong(this.b);
        x3f.l(parcel, 4, this.c);
        x3f.l(parcel, 5, this.d);
        x3f.q(parcel, 6, 8);
        parcel.writeLong(this.e);
        x3f.s(parcel, r);
    }
}
