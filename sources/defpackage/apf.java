package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class apf extends c4 {
    public static final Parcelable.Creator<apf> CREATOR = new knf((byte) 14);
    public final jpe a;
    public final long b;
    public final int c;
    public final String d;
    public final ide e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public apf(jpe jpeVar, long j, int i, String str, ide ideVar, boolean z, int i2, int i3, String str2) {
        this.a = jpeVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = ideVar;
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
        int r = a1f.r(parcel, 20293);
        a1f.k(parcel, 1, this.a, i);
        a1f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        a1f.l(parcel, 4, this.d);
        a1f.k(parcel, 5, this.e, i);
        a1f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        a1f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        a1f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        a1f.l(parcel, 9, this.r);
        a1f.s(parcel, r);
    }
}
