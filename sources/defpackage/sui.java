package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class sui extends e4 {
    public static final Parcelable.Creator<sui> CREATOR = new cti((byte) 14);
    public final evh a;
    public final long b;
    public final int c;
    public final String d;
    public final hjh e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public sui(evh evhVar, long j, int i, String str, hjh hjhVar, boolean z, int i2, int i3, String str2) {
        this.a = evhVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = hjhVar;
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
        int r = o8i.r(parcel, 20293);
        o8i.k(parcel, 1, this.a, i);
        o8i.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        o8i.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        o8i.l(parcel, 4, this.d);
        o8i.k(parcel, 5, this.e, i);
        o8i.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        o8i.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        o8i.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        o8i.l(parcel, 9, this.r);
        o8i.s(parcel, r);
    }
}
