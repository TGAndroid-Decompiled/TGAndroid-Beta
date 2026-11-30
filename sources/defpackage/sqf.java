package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Locale;
public final class sqf extends c4 {
    public static final Parcelable.Creator<sqf> CREATOR = new cpf((byte) 14);
    public final bre a;
    public final long b;
    public final int c;
    public final String d;
    public final cfe e;
    public final boolean f;
    public final int h;
    public final int n;
    public final String r;

    public sqf(bre breVar, long j, int i, String str, cfe cfeVar, boolean z, int i2, int i3, String str2) {
        this.a = breVar;
        this.b = j;
        this.c = i;
        this.d = str;
        this.e = cfeVar;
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
        int r = u2f.r(parcel, 20293);
        u2f.k(parcel, 1, this.a, i);
        u2f.q(parcel, 2, 8);
        parcel.writeLong(this.b);
        u2f.q(parcel, 3, 4);
        parcel.writeInt(this.c);
        u2f.l(parcel, 4, this.d);
        u2f.k(parcel, 5, this.e, i);
        u2f.q(parcel, 6, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u2f.q(parcel, 7, 4);
        parcel.writeInt(this.h);
        u2f.q(parcel, 8, 4);
        parcel.writeInt(this.n);
        u2f.l(parcel, 9, this.r);
        u2f.s(parcel, r);
    }
}
