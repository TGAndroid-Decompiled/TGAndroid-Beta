package defpackage;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
public final class kna extends c4 {
    public static final Parcelable.Creator<kna> CREATOR = new p8d((byte) 24);
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Uri e;
    public final String f;
    public final String h;
    public final String n;
    public final a09 r;

    public kna(String str, String str2, String str3, String str4, Uri uri, String str5, String str6, String str7, a09 a09Var) {
        vye.h(str);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = uri;
        this.f = str5;
        this.h = str6;
        this.n = str7;
        this.r = a09Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kna)) {
            return false;
        }
        kna knaVar = (kna) obj;
        if (!txe.a(this.a, knaVar.a) || !txe.a(this.b, knaVar.b) || !txe.a(this.c, knaVar.c) || !txe.a(this.d, knaVar.d) || !txe.a(this.e, knaVar.e) || !txe.a(this.f, knaVar.f) || !txe.a(this.h, knaVar.h) || !txe.a(this.n, knaVar.n) || !txe.a(this.r, knaVar.r)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.n, this.r});
    }

    @Override
    public final void writeToParcel(Parcel parcel, int i) {
        int r = a1f.r(parcel, 20293);
        a1f.l(parcel, 1, this.a);
        a1f.l(parcel, 2, this.b);
        a1f.l(parcel, 3, this.c);
        a1f.l(parcel, 4, this.d);
        a1f.k(parcel, 5, this.e, i);
        a1f.l(parcel, 6, this.f);
        a1f.l(parcel, 7, this.h);
        a1f.l(parcel, 8, this.n);
        a1f.k(parcel, 9, this.r, i);
        a1f.s(parcel, r);
    }
}
