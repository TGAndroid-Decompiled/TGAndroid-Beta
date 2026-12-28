package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class fdi extends c4 {
    public static final Parcelable.Creator<fdi> CREATOR = new d2i((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public fdi(String str, int i, int i2, String str2, j9h j9hVar) {
        dvh.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = j9hVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof fdi) {
            fdi fdiVar = (fdi) obj;
            if (tth.a(this.a, fdiVar.a) && this.b == fdiVar.b && this.c == fdiVar.c && tth.a(this.h, fdiVar.h) && tth.a(this.d, fdiVar.d) && tth.a(this.e, fdiVar.e) && this.f == fdiVar.f && this.n == fdiVar.n && this.r == fdiVar.r) {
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
        return emb.k(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 2, this.a);
        wwh.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        wwh.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        wwh.l(parcel, 5, this.d);
        wwh.l(parcel, 6, this.e);
        wwh.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        wwh.l(parcel, 8, this.h);
        wwh.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        wwh.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        wwh.s(parcel, r);
    }

    public fdi(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
