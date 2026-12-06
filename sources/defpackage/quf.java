package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class quf extends c4 {
    public static final Parcelable.Creator<quf> CREATOR = new zsf((byte) 14);
    public final xue a;
    public final long b;
    public final int c;
    public final String d;
    public final yie e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public quf(xue xueVar, long j, int i, String str, yie yieVar, boolean z, int i2, int i3, String str2) {
        this.a = xueVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = yieVar;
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
        int r = u6f.r(parcel, 20293);
        u6f.k(parcel, 1, this.a, i);
        u6f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        u6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u6f.l(parcel, 4, this.d);
        u6f.k(parcel, 5, this.e, i);
        u6f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u6f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        u6f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        u6f.l(parcel, 9, this.r);
        u6f.s(parcel, r);
    }
}
