package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u2b extends c4 {
    public static final Parcelable.Creator<u2b> CREATOR = new msd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final me9 r;

    public u2b(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, me9 me9Var) {
        rjf.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = me9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u2b)) {
            return false;
        }
        u2b u2bVar = (u2b) obj;
        if (!lif.a(this.a, u2bVar.a) || !lif.a(this.b, u2bVar.b) || !lif.a(this.c, u2bVar.c) || !lif.a(this.d, u2bVar.d) || !lif.a(this.e, u2bVar.e) || !lif.a(this.f, u2bVar.f) || !lif.a(this.h, u2bVar.h) || !lif.a(this.n, u2bVar.n) || !lif.a(this.r, u2bVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = nlf.r(parcel, 20293);
        nlf.l(parcel, 1, this.a);
        nlf.l(parcel, 2, this.b);
        nlf.l(parcel, 3, this.c);
        nlf.l(parcel, 4, this.d);
        nlf.k(parcel, 5, this.e, i);
        nlf.l(parcel, 6, this.f);
        nlf.l(parcel, 7, this.h);
        nlf.l(parcel, 8, this.n);
        nlf.k(parcel, 9, this.r, i);
        nlf.s(parcel, r);
    }
}
