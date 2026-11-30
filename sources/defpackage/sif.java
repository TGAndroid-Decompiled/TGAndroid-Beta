package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class sif extends c4 {
    public static final Parcelable.Creator<sif> CREATOR = new q7f((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public sif(String str, int i, int i2, String str2, uee ueeVar) {
        vye.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = ueeVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sif) {
            sif sifVar = (sif) obj;
            if (txe.a(this.a, sifVar.a) && this.b == sifVar.b && this.c == sifVar.c && txe.a(this.h, sifVar.h) && txe.a(this.d, sifVar.d) && txe.a(this.e, sifVar.e) && this.f == sifVar.f && this.n == sifVar.n && this.r == sifVar.r) {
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
        return ck9.l(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 2, this.a);
        a1f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        a1f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        a1f.l(parcel, 5, this.d);
        a1f.l(parcel, 6, this.e);
        a1f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        a1f.l(parcel, 8, this.h);
        a1f.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        a1f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        a1f.s(parcel, r);
    }

    public sif(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
