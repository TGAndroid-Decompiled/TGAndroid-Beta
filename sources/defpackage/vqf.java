package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vqf extends c4 {
    public static final Parcelable.Creator<vqf> CREATOR = new sff((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public vqf(String str, int i, int i2, String str2, xme xmeVar) {
        j7f.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = xmeVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof vqf) {
            vqf vqfVar = (vqf) obj;
            if (h6f.a(this.a, vqfVar.a) && this.b == vqfVar.b && this.c == vqfVar.c && h6f.a(this.h, vqfVar.h) && h6f.a(this.d, vqfVar.d) && h6f.a(this.e, vqfVar.e) && this.f == vqfVar.f && this.n == vqfVar.n && this.r == vqfVar.r) {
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
        return ps9.k(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 2, this.a);
        m9f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        m9f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        m9f.l(parcel, 5, this.d);
        m9f.l(parcel, 6, this.e);
        m9f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        m9f.l(parcel, 8, this.h);
        m9f.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        m9f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        m9f.s(parcel, r);
    }

    public vqf(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
