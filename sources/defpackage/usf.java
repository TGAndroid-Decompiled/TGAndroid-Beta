package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class usf extends c4 {
    public static final Parcelable.Creator<usf> CREATOR = new erf((byte) 14);
    public final cte a;
    public final long b;
    public final int c;
    public final String d;
    public final dhe e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public usf(cte cteVar, long j, int i, String str, dhe dheVar, boolean z, int i2, int i3, String str2) {
        this.a = cteVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = dheVar;
        this.f = z;
        this.h = i2;
        this.n = i3;
        this.r = str2;
    }

    public final String toString() {
        Locale locale = Locale.US;
        return "UsageInfo[documentId=" + this.a + ", timestamp=" + this.b + ", usageType=" + this.c + ", status=" + this.n + "]";
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.k(parcel, 1, this.a, i);
        v4f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        v4f.l(parcel, 4, this.d);
        v4f.k(parcel, 5, this.e, i);
        v4f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        v4f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        v4f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        v4f.l(parcel, 9, this.r);
        v4f.s(parcel, r);
    }
}
