package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class tk5 {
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
    public final is5 l;
    public final is5 m;
    public final se9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public tk5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        v2f.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = is5.q(arrayList2);
        this.m = is5.q(arrayList3);
        this.n = is5.w(new b23((byte) 25), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof tk5) {
                tk5 tk5Var = (tk5) obj;
                if (this.d == tk5Var.d && this.e == tk5Var.e && this.f == tk5Var.f && this.g == tk5Var.g && this.i == tk5Var.i && this.j == tk5Var.j && this.k == tk5Var.k && this.o == tk5Var.o && this.r == tk5Var.r && this.s == tk5Var.s && this.a.equals(tk5Var.a) && Objects.equals(this.b, tk5Var.b) && Objects.equals(this.c, tk5Var.c) && this.h.equals(tk5Var.h) && Objects.equals(this.l, tk5Var.l) && Objects.equals(this.m, tk5Var.m) && Objects.equals(this.n, tk5Var.n) && Objects.equals(this.p, tk5Var.p) && Objects.equals(this.q, tk5Var.q) && Objects.equals(this.t, tk5Var.t)) {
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
