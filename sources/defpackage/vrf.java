package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class vrf extends c4 {
    public static final Parcelable.Creator<vrf> CREATOR = new fqf((byte) 14);
    public final ese a;
    public final long b;
    public final int c;
    public final String d;
    public final fge e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public vrf(ese eseVar, long j, int i, String str, fge fgeVar, boolean z, int i2, int i3, String str2) {
        this.a = eseVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = fgeVar;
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
        int r = y3f.r(parcel, 20293);
        y3f.k(parcel, 1, this.a, i);
        y3f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        y3f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        y3f.l(parcel, 4, this.d);
        y3f.k(parcel, 5, this.e, i);
        y3f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        y3f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        y3f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        y3f.l(parcel, 9, this.r);
        y3f.s(parcel, r);
    }
}
