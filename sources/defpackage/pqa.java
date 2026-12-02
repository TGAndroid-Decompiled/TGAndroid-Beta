package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class pqa extends c4 {
    public static final Parcelable.Creator<pqa> CREATOR = new kcd((byte) 24);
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
        v2f.h(str);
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
        if (!q1f.a(this.a, pqaVar.a) || !q1f.a(this.b, pqaVar.b) || !q1f.a(this.c, pqaVar.c) || !q1f.a(this.d, pqaVar.d) || !q1f.a(this.e, pqaVar.e) || !q1f.a(this.f, pqaVar.f) || !q1f.a(this.h, pqaVar.h) || !q1f.a(this.n, pqaVar.n) || !q1f.a(this.r, pqaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = w4f.r(parcel, 20293);
        w4f.l(parcel, 1, this.a);
        w4f.l(parcel, 2, this.b);
        w4f.l(parcel, 3, this.c);
        w4f.l(parcel, 4, this.d);
        w4f.k(parcel, 5, this.e, i);
        w4f.l(parcel, 6, this.f);
        w4f.l(parcel, 7, this.h);
        w4f.l(parcel, 8, this.n);
        w4f.k(parcel, 9, this.r, i);
        w4f.s(parcel, r);
    }
}
