package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pqa extends c4 {
    public static final Parcelable.Creator<pqa> CREATOR = new jcd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final e39 r;

    public pqa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, e39 e39Var) {
        u2f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = e39Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pqa)) {
            return false;
        }
        pqa pqaVar = (pqa) obj;
        if (!p1f.a(this.a, pqaVar.a) || !p1f.a(this.b, pqaVar.b) || !p1f.a(this.c, pqaVar.c) || !p1f.a(this.d, pqaVar.d) || !p1f.a(this.e, pqaVar.e) || !p1f.a(this.f, pqaVar.f) || !p1f.a(this.h, pqaVar.h) || !p1f.a(this.n, pqaVar.n) || !p1f.a(this.r, pqaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = v4f.r(parcel, 20293);
        v4f.l(parcel, 1, this.a);
        v4f.l(parcel, 2, this.b);
        v4f.l(parcel, 3, this.c);
        v4f.l(parcel, 4, this.d);
        v4f.k(parcel, 5, this.e, i);
        v4f.l(parcel, 6, this.f);
        v4f.l(parcel, 7, this.h);
        v4f.l(parcel, 8, this.n);
        v4f.k(parcel, 9, this.r, i);
        v4f.s(parcel, r);
    }
}
