package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class r3g extends c4 {
    public static final Parcelable.Creator<r3g> CREATOR = new psf((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public r3g(String str, int i, int i2, String str2, vze vzeVar) {
        zkf.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = vzeVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof r3g) {
            r3g r3gVar = (r3g) obj;
            if (tjf.a(this.a, r3gVar.a) && this.b == r3gVar.b && this.c == r3gVar.c && tjf.a(this.h, r3gVar.h) && tjf.a(this.d, r3gVar.d) && tjf.a(this.e, r3gVar.e) && this.f == r3gVar.f && this.n == r3gVar.n && this.r == r3gVar.r) {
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
        return xyb.i(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 2, this.a);
        umf.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        umf.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        umf.l(parcel, 5, this.d);
        umf.l(parcel, 6, this.e);
        umf.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        umf.l(parcel, 8, this.h);
        umf.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        umf.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        umf.s(parcel, r);
    }

    public r3g(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
