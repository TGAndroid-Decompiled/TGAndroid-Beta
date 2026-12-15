package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class in5 {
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
    public final yu5 l;
    public final yu5 m;
    public final ii9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public in5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        k7f.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = yu5.q(arrayList2);
        this.m = yu5.q(arrayList3);
        this.n = yu5.w(new v23((byte) 26), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof in5) {
                in5 in5Var = (in5) obj;
                if (this.d == in5Var.d && this.e == in5Var.e && this.f == in5Var.f && this.g == in5Var.g && this.i == in5Var.i && this.j == in5Var.j && this.k == in5Var.k && this.o == in5Var.o && this.r == in5Var.r && this.s == in5Var.s && this.a.equals(in5Var.a) && Objects.equals(this.b, in5Var.b) && Objects.equals(this.c, in5Var.c) && this.h.equals(in5Var.h) && Objects.equals(this.l, in5Var.l) && Objects.equals(this.m, in5Var.m) && Objects.equals(this.n, in5Var.n) && Objects.equals(this.p, in5Var.p) && Objects.equals(this.q, in5Var.q) && Objects.equals(this.t, in5Var.t)) {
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
