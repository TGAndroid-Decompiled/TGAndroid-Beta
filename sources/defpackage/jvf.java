package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class jvf extends c4 {
    public static final Parcelable.Creator<jvf> CREATOR = new stf((byte) 14);
    public final qve a;
    public final long b;
    public final int c;
    public final String d;
    public final rje e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public jvf(qve qveVar, long j, int i, String str, rje rjeVar, boolean z, int i2, int i3, String str2) {
        this.a = qveVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = rjeVar;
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
        int r = r7f.r(parcel, 20293);
        r7f.k(parcel, 1, this.a, i);
        r7f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        r7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        r7f.l(parcel, 4, this.d);
        r7f.k(parcel, 5, this.e, i);
        r7f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        r7f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        r7f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        r7f.l(parcel, 9, this.r);
        r7f.s(parcel, r);
    }
}
