package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class q8g extends c4 {
    public static final Parcelable.Creator<q8g> CREATOR = new a7g((byte) 14);
    public final a9f a;
    public final long b;
    public final int c;
    public final String d;
    public final cxe e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public q8g(a9f a9fVar, long j, int i, String str, cxe cxeVar, boolean z, int i2, int i3, String str2) {
        this.a = a9fVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = cxeVar;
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
        int r = nlf.r(parcel, 20293);
        nlf.k(parcel, 1, this.a, i);
        nlf.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        nlf.l(parcel, 4, this.d);
        nlf.k(parcel, 5, this.e, i);
        nlf.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        nlf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        nlf.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        nlf.l(parcel, 9, this.r);
        nlf.s(parcel, r);
    }
}
