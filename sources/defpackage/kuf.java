package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class kuf extends c4 {
    public static final Parcelable.Creator<kuf> CREATOR = new tsf((byte) 14);
    public final sue a;
    public final long b;
    public final int c;
    public final String d;
    public final tie e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public kuf(sue sueVar, long j, int i, String str, tie tieVar, boolean z, int i2, int i3, String str2) {
        this.a = sueVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = tieVar;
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
        int r = q6f.r(parcel, 20293);
        q6f.k(parcel, 1, this.a, i);
        q6f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        q6f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        q6f.l(parcel, 4, this.d);
        q6f.k(parcel, 5, this.e, i);
        q6f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        q6f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        q6f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        q6f.l(parcel, 9, this.r);
        q6f.s(parcel, r);
    }
}
