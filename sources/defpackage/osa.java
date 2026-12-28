package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class osa extends c4 {
    public static final Parcelable.Creator<osa> CREATOR = new l3g((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final i69 r;

    public osa(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, i69 i69Var) {
        dvh.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = i69Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof osa)) {
            return false;
        }
        osa osaVar = (osa) obj;
        if (!tth.a(this.a, osaVar.a) || !tth.a(this.b, osaVar.b) || !tth.a(this.c, osaVar.c) || !tth.a(this.d, osaVar.d) || !tth.a(this.e, osaVar.e) || !tth.a(this.f, osaVar.f) || !tth.a(this.h, osaVar.h) || !tth.a(this.n, osaVar.n) || !tth.a(this.r, osaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = wwh.r(parcel, 20293);
        wwh.l(parcel, 1, this.a);
        wwh.l(parcel, 2, this.b);
        wwh.l(parcel, 3, this.c);
        wwh.l(parcel, 4, this.d);
        wwh.k(parcel, 5, this.e, i);
        wwh.l(parcel, 6, this.f);
        wwh.l(parcel, 7, this.h);
        wwh.l(parcel, 8, this.n);
        wwh.k(parcel, 9, this.r, i);
        wwh.s(parcel, r);
    }
}
