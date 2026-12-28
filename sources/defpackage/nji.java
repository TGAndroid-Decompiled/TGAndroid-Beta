package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class nji extends c4 {
    public static final Parcelable.Creator<nji> CREATOR = new xhi((byte) 14);
    public final wjh a;
    public final long b;
    public final int c;
    public final String d;
    public final z7h e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public nji(wjh wjhVar, long j, int i, String str, z7h z7hVar, boolean z, int i2, int i3, String str2) {
        this.a = wjhVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = z7hVar;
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
        int r = wwh.r(parcel, 20293);
        wwh.k(parcel, 1, this.a, i);
        wwh.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        wwh.l(parcel, 4, this.d);
        wwh.k(parcel, 5, this.e, i);
        wwh.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        wwh.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        wwh.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        wwh.l(parcel, 9, this.r);
        wwh.s(parcel, r);
    }
}
