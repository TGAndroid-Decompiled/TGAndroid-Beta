package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class i2g extends c4 {
    public static final Parcelable.Creator<i2g> CREATOR = new grf((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public i2g(String str, int i, int i2, String str2, mye myeVar) {
        rjf.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = myeVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof i2g) {
            i2g i2gVar = (i2g) obj;
            if (lif.a(this.a, i2gVar.a) && this.b == i2gVar.b && this.c == i2gVar.c && lif.a(this.h, i2gVar.h) && lif.a(this.d, i2gVar.d) && lif.a(this.e, i2gVar.e) && this.f == i2gVar.f && this.n == i2gVar.n && this.r == i2gVar.r) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b), Integer.valueOf(this.c), this.h, this.d, this.e, Boolean.valueOf(this.f), Boolean.valueOf(this.n), Integer.valueOf(this.r)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayLoggerContext[package=");
        sb.append(this.a);
        sb.append(",packageVersionCode=");
        sb.append(this.b);
        sb.append(",logSource=");
        sb.append(this.c);
        sb.append(",logSourceName=");
        sb.append(this.h);
        sb.append(",uploadAccount=");
        sb.append(this.d);
        sb.append(",loggingId=");
        sb.append(this.e);
        sb.append(",logAndroidId=");
        sb.append(this.f);
        sb.append(",isAnonymous=");
        sb.append(this.n);
        sb.append(",qosTier=");
        return bxb.j(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 2, this.a);
        nlf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        nlf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        nlf.l(parcel, 5, this.d);
        nlf.l(parcel, 6, this.e);
        nlf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        nlf.l(parcel, 8, this.h);
        nlf.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        nlf.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        nlf.s(parcel, r);
    }

    public i2g(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = z;
        this.h = str4;
        this.n = z2;
        this.r = i3;
    }
}
