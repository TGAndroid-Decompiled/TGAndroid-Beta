package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class g2b extends c4 {
    public static final Parcelable.Creator<g2b> CREATOR = new ird((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final td9 r;

    public g2b(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, td9 td9Var) {
        mif.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = td9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g2b)) {
            return false;
        }
        g2b g2bVar = (g2b) obj;
        if (!ghf.a(this.a, g2bVar.a) || !ghf.a(this.b, g2bVar.b) || !ghf.a(this.c, g2bVar.c) || !ghf.a(this.d, g2bVar.d) || !ghf.a(this.e, g2bVar.e) || !ghf.a(this.f, g2bVar.f) || !ghf.a(this.h, g2bVar.h) || !ghf.a(this.n, g2bVar.n) || !ghf.a(this.r, g2bVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = hkf.r(parcel, 20293);
        hkf.l(parcel, 1, this.a);
        hkf.l(parcel, 2, this.b);
        hkf.l(parcel, 3, this.c);
        hkf.l(parcel, 4, this.d);
        hkf.k(parcel, 5, this.e, i);
        hkf.l(parcel, 6, this.f);
        hkf.l(parcel, 7, this.h);
        hkf.l(parcel, 8, this.n);
        hkf.k(parcel, 9, this.r, i);
        hkf.s(parcel, r);
    }
}
