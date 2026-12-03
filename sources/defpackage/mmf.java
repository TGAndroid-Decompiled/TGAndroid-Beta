package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mmf extends c4 {
    public static final Parcelable.Creator<mmf> CREATOR = new kbf((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public mmf(String str, int i, int i2, String str2, oie oieVar) {
        u2f.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = oieVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof mmf) {
            mmf mmfVar = (mmf) obj;
            if (p1f.a(this.a, mmfVar.a) && this.b == mmfVar.b && this.c == mmfVar.c && p1f.a(this.h, mmfVar.h) && p1f.a(this.d, mmfVar.d) && p1f.a(this.e, mmfVar.e) && this.f == mmfVar.f && this.n == mmfVar.n && this.r == mmfVar.r) {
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
        return cn9.l(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 2, this.a);
        v4f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        v4f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        v4f.l(parcel, 5, this.d);
        v4f.l(parcel, 6, this.e);
        v4f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        v4f.l(parcel, 8, this.h);
        v4f.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        v4f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        v4f.s(parcel, r);
    }

    public mmf(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
