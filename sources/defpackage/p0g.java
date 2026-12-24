package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class p0g extends c4 {
    public static final Parcelable.Creator<p0g> CREATOR = new zyf((byte) 14);
    public final x0f a;
    public final long b;
    public final int c;
    public final String d;
    public final zoe e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public p0g(x0f x0fVar, long j, int i, String str, zoe zoeVar, boolean z, int i2, int i3, String str2) {
        this.a = x0fVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = zoeVar;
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
        int r = ucf.r(parcel, 20293);
        ucf.k(parcel, 1, this.a, i);
        ucf.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        ucf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        ucf.l(parcel, 4, this.d);
        ucf.k(parcel, 5, this.e, i);
        ucf.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        ucf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        ucf.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        ucf.l(parcel, 9, this.r);
        ucf.s(parcel, r);
    }
}
