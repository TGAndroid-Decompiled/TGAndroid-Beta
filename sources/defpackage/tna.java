package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class tna extends c4 {
    public static final Parcelable.Creator<tna> CREATOR = new b9d((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final i09 r;

    public tna(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, i09 i09Var) {
        hze.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = i09Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tna)) {
            return false;
        }
        tna tnaVar = (tna) obj;
        if (!fye.a(this.a, tnaVar.a) || !fye.a(this.b, tnaVar.b) || !fye.a(this.c, tnaVar.c) || !fye.a(this.d, tnaVar.d) || !fye.a(this.e, tnaVar.e) || !fye.a(this.f, tnaVar.f) || !fye.a(this.h, tnaVar.h) || !fye.a(this.n, tnaVar.n) || !fye.a(this.r, tnaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = m1f.r(parcel, 20293);
        m1f.l(parcel, 1, this.a);
        m1f.l(parcel, 2, this.b);
        m1f.l(parcel, 3, this.c);
        m1f.l(parcel, 4, this.d);
        m1f.k(parcel, 5, this.e, i);
        m1f.l(parcel, 6, this.f);
        m1f.l(parcel, 7, this.h);
        m1f.l(parcel, 8, this.n);
        m1f.k(parcel, 9, this.r, i);
        m1f.s(parcel, r);
    }
}
