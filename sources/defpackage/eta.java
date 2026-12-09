package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class eta extends c4 {
    public static final Parcelable.Creator<eta> CREATOR = new xed((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final e69 r;

    public eta(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, e69 e69Var) {
        o5f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = e69Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof eta)) {
            return false;
        }
        eta etaVar = (eta) obj;
        if (!m4f.a(this.a, etaVar.a) || !m4f.a(this.b, etaVar.b) || !m4f.a(this.c, etaVar.c) || !m4f.a(this.d, etaVar.d) || !m4f.a(this.e, etaVar.e) || !m4f.a(this.f, etaVar.f) || !m4f.a(this.h, etaVar.h) || !m4f.a(this.n, etaVar.n) || !m4f.a(this.r, etaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = r7f.r(parcel, 20293);
        r7f.l(parcel, 1, this.a);
        r7f.l(parcel, 2, this.b);
        r7f.l(parcel, 3, this.c);
        r7f.l(parcel, 4, this.d);
        r7f.k(parcel, 5, this.e, i);
        r7f.l(parcel, 6, this.f);
        r7f.l(parcel, 7, this.h);
        r7f.l(parcel, 8, this.n);
        r7f.k(parcel, 9, this.r, i);
        r7f.s(parcel, r);
    }
}
