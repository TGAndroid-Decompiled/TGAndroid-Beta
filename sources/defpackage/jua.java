package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class jua extends c4 {
    public static final Parcelable.Creator<jua> CREATOR = new rgd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final y69 r;

    public jua(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, y69 y69Var) {
        j7f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = y69Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof jua)) {
            return false;
        }
        jua juaVar = (jua) obj;
        if (!h6f.a(this.a, juaVar.a) || !h6f.a(this.b, juaVar.b) || !h6f.a(this.c, juaVar.c) || !h6f.a(this.d, juaVar.d) || !h6f.a(this.e, juaVar.e) || !h6f.a(this.f, juaVar.f) || !h6f.a(this.h, juaVar.h) || !h6f.a(this.n, juaVar.n) || !h6f.a(this.r, juaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m9f.r(parcel, 20293);
        m9f.l(parcel, 1, this.a);
        m9f.l(parcel, 2, this.b);
        m9f.l(parcel, 3, this.c);
        m9f.l(parcel, 4, this.d);
        m9f.k(parcel, 5, this.e, i);
        m9f.l(parcel, 6, this.f);
        m9f.l(parcel, 7, this.h);
        m9f.l(parcel, 8, this.n);
        m9f.k(parcel, 9, this.r, i);
        m9f.s(parcel, r);
    }
}
