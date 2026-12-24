package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class u3b extends c4 {
    public static final Parcelable.Creator<u3b> CREATOR = new vtd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final lf9 r;

    public u3b(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, lf9 lf9Var) {
        zkf.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = lf9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u3b)) {
            return false;
        }
        u3b u3bVar = (u3b) obj;
        if (!tjf.a(this.a, u3bVar.a) || !tjf.a(this.b, u3bVar.b) || !tjf.a(this.c, u3bVar.c) || !tjf.a(this.d, u3bVar.d) || !tjf.a(this.e, u3bVar.e) || !tjf.a(this.f, u3bVar.f) || !tjf.a(this.h, u3bVar.h) || !tjf.a(this.n, u3bVar.n) || !tjf.a(this.r, u3bVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = umf.r(parcel, 20293);
        umf.l(parcel, 1, this.a);
        umf.l(parcel, 2, this.b);
        umf.l(parcel, 3, this.c);
        umf.l(parcel, 4, this.d);
        umf.k(parcel, 5, this.e, i);
        umf.l(parcel, 6, this.f);
        umf.l(parcel, 7, this.h);
        umf.l(parcel, 8, this.n);
        umf.k(parcel, 9, this.r, i);
        umf.s(parcel, r);
    }
}
