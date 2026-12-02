package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class vsf extends c4 {
    public static final Parcelable.Creator<vsf> CREATOR = new frf((byte) 14);
    public final dte a;
    public final long b;
    public final int c;
    public final String d;
    public final ehe e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public vsf(dte dteVar, long j, int i, String str, ehe eheVar, boolean z, int i2, int i3, String str2) {
        this.a = dteVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = eheVar;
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
        int r = w4f.r(parcel, 20293);
        w4f.k(parcel, 1, this.a, i);
        w4f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        w4f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        w4f.l(parcel, 4, this.d);
        w4f.k(parcel, 5, this.e, i);
        w4f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        w4f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        w4f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        w4f.l(parcel, 9, this.r);
        w4f.s(parcel, r);
    }
}
