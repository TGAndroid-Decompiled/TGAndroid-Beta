package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vra extends c4 {
    public static final Parcelable.Creator<vra> CREATOR = new ydd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final m49 r;

    public vra(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, m49 m49Var) {
        n4f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = m49Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vra)) {
            return false;
        }
        vra vraVar = (vra) obj;
        if (!k3f.a(this.a, vraVar.a) || !k3f.a(this.b, vraVar.b) || !k3f.a(this.c, vraVar.c) || !k3f.a(this.d, vraVar.d) || !k3f.a(this.e, vraVar.e) || !k3f.a(this.f, vraVar.f) || !k3f.a(this.h, vraVar.h) || !k3f.a(this.n, vraVar.n) || !k3f.a(this.r, vraVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = q6f.r(parcel, 20293);
        q6f.l(parcel, 1, this.a);
        q6f.l(parcel, 2, this.b);
        q6f.l(parcel, 3, this.c);
        q6f.l(parcel, 4, this.d);
        q6f.k(parcel, 5, this.e, i);
        q6f.l(parcel, 6, this.f);
        q6f.l(parcel, 7, this.h);
        q6f.l(parcel, 8, this.n);
        q6f.k(parcel, 9, this.r, i);
        q6f.s(parcel, r);
    }
}
