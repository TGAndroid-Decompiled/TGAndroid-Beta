package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class mpf extends c4 {
    public static final Parcelable.Creator<mpf> CREATOR = new wnf((byte) 14);
    public final vpe a;
    public final long b;
    public final int c;
    public final String d;
    public final wde e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public mpf(vpe vpeVar, long j, int i, String str, wde wdeVar, boolean z, int i2, int i3, String str2) {
        this.a = vpeVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = wdeVar;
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
        int r = m1f.r(parcel, 20293);
        m1f.k(parcel, 1, this.a, i);
        m1f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        m1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m1f.l(parcel, 4, this.d);
        m1f.k(parcel, 5, this.e, i);
        m1f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m1f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        m1f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        m1f.l(parcel, 9, this.r);
        m1f.s(parcel, r);
    }
}
