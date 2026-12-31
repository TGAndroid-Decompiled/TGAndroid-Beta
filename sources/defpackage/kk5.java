package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class kk5 {
    public final String a;
    public final Uri b;
    public final Uri c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final ArrayList h;
    public final boolean i;
    public final long j;
    public final long k;
    public final vr5 l;
    public final vr5 m;
    public final wd9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public kk5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        boolean z3;
        if (uri == null ? uri2 != null : uri2 == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        a7i.f(z3);
        this.a = str;
        this.b = uri;
        this.c = uri2;
        this.d = j;
        this.e = j2;
        this.f = j3;
        this.g = j4;
        this.h = arrayList;
        this.i = z;
        this.j = j5;
        this.k = j6;
        this.l = vr5.q(arrayList2);
        this.m = vr5.q(arrayList3);
        this.n = vr5.x(new m03((byte) 27), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof kk5) {
                kk5 kk5Var = (kk5) obj;
                if (this.d == kk5Var.d && this.e == kk5Var.e && this.f == kk5Var.f && this.g == kk5Var.g && this.i == kk5Var.i && this.j == kk5Var.j && this.k == kk5Var.k && this.o == kk5Var.o && this.r == kk5Var.r && this.s == kk5Var.s && this.a.equals(kk5Var.a) && Objects.equals(this.b, kk5Var.b) && Objects.equals(this.c, kk5Var.c) && this.h.equals(kk5Var.h) && Objects.equals(this.l, kk5Var.l) && Objects.equals(this.m, kk5Var.m) && Objects.equals(this.n, kk5Var.n) && Objects.equals(this.p, kk5Var.p) && Objects.equals(this.q, kk5Var.q) && Objects.equals(this.t, kk5Var.t)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, this.c, Long.valueOf(this.d), Long.valueOf(this.e), Long.valueOf(this.f), Long.valueOf(this.g), this.h, Boolean.valueOf(this.i), Long.valueOf(this.j), Long.valueOf(this.k), this.l, this.m, this.n, Boolean.valueOf(this.o), this.p, this.q, Long.valueOf(this.r), Long.valueOf(this.s), this.t);
    }
}
