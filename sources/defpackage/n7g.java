package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class n7g extends c4 {
    public static final Parcelable.Creator<n7g> CREATOR = new x5g((byte) 14);
    public final w7f a;
    public final long b;
    public final int c;
    public final String d;
    public final xve e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public n7g(w7f w7fVar, long j, int i, String str, xve xveVar, boolean z, int i2, int i3, String str2) {
        this.a = w7fVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = xveVar;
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
        int r = hkf.r(parcel, 20293);
        hkf.k(parcel, 1, this.a, i);
        hkf.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        hkf.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        hkf.l(parcel, 4, this.d);
        hkf.k(parcel, 5, this.e, i);
        hkf.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        hkf.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        hkf.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        hkf.l(parcel, 9, this.r);
        hkf.s(parcel, r);
    }
}
