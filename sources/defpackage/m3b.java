package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class m3b extends c4 {
    public static final Parcelable.Creator<m3b> CREATOR = new bdf((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final if9 r;

    public m3b(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, if9 if9Var) {
        g4h.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = if9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m3b)) {
            return false;
        }
        m3b m3bVar = (m3b) obj;
        if (!a3h.a(this.a, m3bVar.a) || !a3h.a(this.b, m3bVar.b) || !a3h.a(this.c, m3bVar.c) || !a3h.a(this.d, m3bVar.d) || !a3h.a(this.e, m3bVar.e) || !a3h.a(this.f, m3bVar.f) || !a3h.a(this.h, m3bVar.h) || !a3h.a(this.n, m3bVar.n) || !a3h.a(this.r, m3bVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = g6h.r(parcel, 20293);
        g6h.l(parcel, 1, this.a);
        g6h.l(parcel, 2, this.b);
        g6h.l(parcel, 3, this.c);
        g6h.l(parcel, 4, this.d);
        g6h.k(parcel, 5, this.e, i);
        g6h.l(parcel, 6, this.f);
        g6h.l(parcel, 7, this.h);
        g6h.l(parcel, 8, this.n);
        g6h.k(parcel, 9, this.r, i);
        g6h.s(parcel, r);
    }
}
