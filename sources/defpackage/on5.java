package defpackage;

import android.net.Uri;
import j$.util.Objects;
import java.util.ArrayList;
public final class on5 {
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
    public final fv5 l;
    public final fv5 m;
    public final gj9 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final long r;
    public final long s;
    public final String t;

    public on5(String str, Uri uri, Uri uri2, long j, long j2, long j3, long j4, ArrayList arrayList, boolean z, long j5, long j6, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, boolean z2, String str2, String str3, long j7, long j8, String str4) {
        wyh.f(uri == null ? uri2 != null : uri2 == null);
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
        this.l = fv5.q(arrayList2);
        this.m = fv5.q(arrayList3);
        this.n = fv5.x(new b23((byte) 27), arrayList4);
        this.o = z2;
        this.p = str2;
        this.q = str3;
        this.r = j7;
        this.s = j8;
        this.t = str4;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof on5) {
                on5 on5Var = (on5) obj;
                if (this.d == on5Var.d && this.e == on5Var.e && this.f == on5Var.f && this.g == on5Var.g && this.i == on5Var.i && this.j == on5Var.j && this.k == on5Var.k && this.o == on5Var.o && this.r == on5Var.r && this.s == on5Var.s && this.a.equals(on5Var.a) && Objects.equals(this.b, on5Var.b) && Objects.equals(this.c, on5Var.c) && this.h.equals(on5Var.h) && Objects.equals(this.l, on5Var.l) && Objects.equals(this.m, on5Var.m) && Objects.equals(this.n, on5Var.n) && Objects.equals(this.p, on5Var.p) && Objects.equals(this.q, on5Var.q) && Objects.equals(this.t, on5Var.t)) {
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
