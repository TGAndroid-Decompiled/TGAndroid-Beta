package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class gua extends c4 {
    public static final Parcelable.Creator<gua> CREATOR = new igd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final v69 r;

    public gua(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, v69 v69Var) {
        z6f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = v69Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gua)) {
            return false;
        }
        gua guaVar = (gua) obj;
        if (!x5f.a(this.a, guaVar.a) || !x5f.a(this.b, guaVar.b) || !x5f.a(this.c, guaVar.c) || !x5f.a(this.d, guaVar.d) || !x5f.a(this.e, guaVar.e) || !x5f.a(this.f, guaVar.f) || !x5f.a(this.h, guaVar.h) || !x5f.a(this.n, guaVar.n) || !x5f.a(this.r, guaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = c9f.r(parcel, 20293);
        c9f.l(parcel, 1, this.a);
        c9f.l(parcel, 2, this.b);
        c9f.l(parcel, 3, this.c);
        c9f.l(parcel, 4, this.d);
        c9f.k(parcel, 5, this.e, i);
        c9f.l(parcel, 6, this.f);
        c9f.l(parcel, 7, this.h);
        c9f.l(parcel, 8, this.n);
        c9f.k(parcel, 9, this.r, i);
        c9f.s(parcel, r);
    }
}
