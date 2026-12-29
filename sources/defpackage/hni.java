package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class hni extends c4 {
    public static final Parcelable.Creator<hni> CREATOR = new rli((byte) 14);
    public final qnh a;
    public final long b;
    public final int c;
    public final String d;
    public final tbh e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public hni(qnh qnhVar, long j, int i, String str, tbh tbhVar, boolean z, int i2, int i3, String str2) {
        this.a = qnhVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = tbhVar;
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
        int r = n0i.r(parcel, 20293);
        n0i.k(parcel, 1, this.a, i);
        n0i.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        n0i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        n0i.l(parcel, 4, this.d);
        n0i.k(parcel, 5, this.e, i);
        n0i.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        n0i.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        n0i.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        n0i.l(parcel, 9, this.r);
        n0i.s(parcel, r);
    }
}
