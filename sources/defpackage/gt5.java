package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class gt5 {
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
    public final x06 l;
    public final x06 m;
    public final zp9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public gt5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        tjf.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = x06.q(arrayList2);
        this.m = x06.q(arrayList3);
        this.n = x06.x(new b53((byte) 26), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof gt5) {
                gt5 gt5Var = (gt5) obj;
                if (this.d == gt5Var.d && this.e == gt5Var.e && this.f == gt5Var.f && this.g == gt5Var.g && this.i == gt5Var.i && this.j == gt5Var.j && this.k == gt5Var.k && this.o == gt5Var.o && this.r == gt5Var.r && this.s == gt5Var.s && this.a.equals(gt5Var.a) && Objects.equals(this.b, gt5Var.b) && Objects.equals(this.c, gt5Var.c) && this.h.equals(gt5Var.h) && Objects.equals(this.l, gt5Var.l) && Objects.equals(this.m, gt5Var.m) && Objects.equals(this.n, gt5Var.n) && Objects.equals(this.p, gt5Var.p) && Objects.equals(this.q, gt5Var.q) && Objects.equals(this.t, gt5Var.t)) {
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
