package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jlf extends c4 {
    public static final Parcelable.Creator<jlf> CREATOR = new haf((byte) 22);
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;
    public final boolean f;
    public final String h;
    public final boolean n;
    public final int r;

    public jlf(String str, int i, int i2, String str2, mhe mheVar) {
        t1f.h(str);
        this.a = str;
        this.b = i;
        this.c = i2;
        this.h = str2;
        this.d = null;
        this.e = null;
        this.f = true;
        this.n = false;
        this.r = mheVar.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jlf) {
            jlf jlfVar = (jlf) obj;
            if (o0f.a(this.a, jlfVar.a) && this.b == jlfVar.b && this.c == jlfVar.c && o0f.a(this.h, jlfVar.h) && o0f.a(this.d, jlfVar.d) && o0f.a(this.e, jlfVar.e) && this.f == jlfVar.f && this.n == jlfVar.n && this.r == jlfVar.r) {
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
        return jm9.k(sb, this.r, "]");
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 2, this.a);
        u3f.q(parcel, 3, 4);
        parcel.writeInt(this.b);
        u3f.q(parcel, 4, 4);
        parcel.writeInt(this.c);
        u3f.l(parcel, 5, this.d);
        u3f.l(parcel, 6, this.e);
        u3f.q(parcel, 7, 4);
        parcel.writeInt(this.f ? 1 : 0);
        u3f.l(parcel, 8, this.h);
        u3f.q(parcel, 9, 4);
        parcel.writeInt(this.n ? 1 : 0);
        u3f.q(parcel, 10, 4);
        parcel.writeInt(this.r);
        u3f.s(parcel, r);
    }

    public jlf(String str, int i, int i2, String str2, String str3, boolean z, String str4, boolean z2, int i3) {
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
