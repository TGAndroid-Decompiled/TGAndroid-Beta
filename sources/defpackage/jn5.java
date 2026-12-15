package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class jn5 {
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
    public final zu5 l;
    public final zu5 m;
    public final ji9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public jn5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        m7f.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = zu5.q(arrayList2);
        this.m = zu5.q(arrayList3);
        this.n = zu5.w(new v23((byte) 26), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof jn5) {
                jn5 jn5Var = (jn5) obj;
                if (this.d == jn5Var.d && this.e == jn5Var.e && this.f == jn5Var.f && this.g == jn5Var.g && this.i == jn5Var.i && this.j == jn5Var.j && this.k == jn5Var.k && this.o == jn5Var.o && this.r == jn5Var.r && this.s == jn5Var.s && this.a.equals(jn5Var.a) && Objects.equals(this.b, jn5Var.b) && Objects.equals(this.c, jn5Var.c) && this.h.equals(jn5Var.h) && Objects.equals(this.l, jn5Var.l) && Objects.equals(this.m, jn5Var.m) && Objects.equals(this.n, jn5Var.n) && Objects.equals(this.p, jn5Var.p) && Objects.equals(this.q, jn5Var.q) && Objects.equals(this.t, jn5Var.t)) {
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
