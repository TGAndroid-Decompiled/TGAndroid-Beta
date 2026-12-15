package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class dxf extends c4 {
    public static final Parcelable.Creator<dxf> CREATOR = new nvf((byte) 14);
    public final lxe a;
    public final long b;
    public final int c;
    public final String d;
    public final mle e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public dxf(lxe lxeVar, long j, int i, String str, mle mleVar, boolean z, int i2, int i3, String str2) {
        this.a = lxeVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = mleVar;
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
        int r = m9f.r(parcel, 20293);
        m9f.k(parcel, 1, this.a, i);
        m9f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        m9f.l(parcel, 4, this.d);
        m9f.k(parcel, 5, this.e, i);
        m9f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m9f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        m9f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        m9f.l(parcel, 9, this.r);
        m9f.s(parcel, r);
    }
}
