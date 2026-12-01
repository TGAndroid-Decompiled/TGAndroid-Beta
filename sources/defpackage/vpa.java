package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class vpa extends c4 {
    public static final Parcelable.Creator<vpa> CREATOR = new hbd((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final j29 r;

    public vpa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, j29 j29Var) {
        t1f.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = j29Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vpa)) {
            return false;
        }
        vpa vpaVar = (vpa) obj;
        if (!o0f.a(this.a, vpaVar.a) || !o0f.a(this.b, vpaVar.b) || !o0f.a(this.c, vpaVar.c) || !o0f.a(this.d, vpaVar.d) || !o0f.a(this.e, vpaVar.e) || !o0f.a(this.f, vpaVar.f) || !o0f.a(this.h, vpaVar.h) || !o0f.a(this.n, vpaVar.n) || !o0f.a(this.r, vpaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = u3f.r(parcel, 20293);
        u3f.l(parcel, 1, this.a);
        u3f.l(parcel, 2, this.b);
        u3f.l(parcel, 3, this.c);
        u3f.l(parcel, 4, this.d);
        u3f.k(parcel, 5, this.e, i);
        u3f.l(parcel, 6, this.f);
        u3f.l(parcel, 7, this.h);
        u3f.l(parcel, 8, this.n);
        u3f.k(parcel, 9, this.r, i);
        u3f.s(parcel, r);
    }
}
