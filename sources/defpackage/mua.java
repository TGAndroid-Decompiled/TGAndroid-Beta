package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class mua extends c4 {
    public static final Parcelable.Creator<mua> CREATOR = new vgd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final b79 r;

    public mua(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, b79 b79Var) {
        n7f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = b79Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mua)) {
            return false;
        }
        mua muaVar = (mua) obj;
        if (!l6f.a(this.a, muaVar.a) || !l6f.a(this.b, muaVar.b) || !l6f.a(this.c, muaVar.c) || !l6f.a(this.d, muaVar.d) || !l6f.a(this.e, muaVar.e) || !l6f.a(this.f, muaVar.f) || !l6f.a(this.h, muaVar.h) || !l6f.a(this.n, muaVar.n) || !l6f.a(this.r, muaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q9f.r(parcel, 20293);
        q9f.l(parcel, 1, this.a);
        q9f.l(parcel, 2, this.b);
        q9f.l(parcel, 3, this.c);
        q9f.l(parcel, 4, this.d);
        q9f.k(parcel, 5, this.e, i);
        q9f.l(parcel, 6, this.f);
        q9f.l(parcel, 7, this.h);
        q9f.l(parcel, 8, this.n);
        q9f.k(parcel, 9, this.r, i);
        q9f.s(parcel, r);
    }
}
