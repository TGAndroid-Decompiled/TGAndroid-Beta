package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class twf extends c4 {
    public static final Parcelable.Creator<twf> CREATOR = new dvf((byte) 14);
    public final bxe a;
    public final long b;
    public final int c;
    public final String d;
    public final cle e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public twf(bxe bxeVar, long j, int i, String str, cle cleVar, boolean z, int i2, int i3, String str2) {
        this.a = bxeVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = cleVar;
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
        int r = c9f.r(parcel, 20293);
        c9f.k(parcel, 1, this.a, i);
        c9f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        c9f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        c9f.l(parcel, 4, this.d);
        c9f.k(parcel, 5, this.e, i);
        c9f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        c9f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        c9f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        c9f.l(parcel, 9, this.r);
        c9f.s(parcel, r);
    }
}
