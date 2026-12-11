package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class bvf extends c4 {
    public static final Parcelable.Creator<bvf> CREATOR = new ktf((byte) 14);
    public final ive a;
    public final long b;
    public final int c;
    public final String d;
    public final kje e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public bvf(ive iveVar, long j, int i, String str, kje kjeVar, boolean z, int i2, int i3, String str2) {
        this.a = iveVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = kjeVar;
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
        int r = i7f.r(parcel, 20293);
        i7f.k(parcel, 1, this.a, i);
        i7f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        i7f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        i7f.l(parcel, 4, this.d);
        i7f.k(parcel, 5, this.e, i);
        i7f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        i7f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        i7f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        i7f.l(parcel, 9, this.r);
        i7f.s(parcel, r);
    }
}
