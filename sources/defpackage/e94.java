package defpackage;

import j$.util.Objects;
public final class e94 {
    public final long a;
    public final long b;
    public final int c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final int h;
    public final jm2 i;
    public final int j;
    public final int k;
    public final int l;
    public final String m;
    public final String n;
    public final byte o;
    public final b94 p;
    public final wd9 q;

    public e94(wd9 wd9Var, long j, long j2, int i, int i2, int i3, String str, String str2, int i4, jm2 jm2Var, int i5, int i6, int i7, String str3, String str4, int i8, b94 b94Var) {
        this.q = wd9Var;
        this.a = j;
        this.b = j2;
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = str;
        this.g = str2;
        this.h = i4;
        this.i = jm2Var;
        this.j = i5;
        this.k = i6;
        this.l = i7;
        this.m = str3;
        this.n = str4;
        this.o = i8;
        this.p = b94Var;
        a(str2, i8, wd9Var, 1);
        a(str4, i8, wd9Var, 2);
    }

    public static void a(String str, int i, wd9 wd9Var, int i2) {
        String str2;
        if (str != null && i != 1) {
            boolean z = false;
            mp4 listIterator = wd9Var.listIterator(0);
            while (listIterator.hasNext()) {
                d94 d94Var = (d94) listIterator.next();
                if (i2 == 1) {
                    str2 = d94Var.d;
                } else {
                    str2 = d94Var.e;
                }
                if (str2 == null) {
                    if (!z) {
                        z = true;
                    } else {
                        return;
                    }
                } else if (!z) {
                    z = true;
                } else {
                    return;
                }
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof e94) {
                e94 e94Var = (e94) obj;
                if (Objects.equals(this.q, e94Var.q) && this.a == e94Var.a && this.b == e94Var.b && this.c == e94Var.c && this.d == e94Var.d && this.e == e94Var.e && Objects.equals(this.f, e94Var.f) && Objects.equals(this.g, e94Var.g) && this.h == e94Var.h && Objects.equals(this.i, e94Var.i) && this.j == e94Var.j && this.k == e94Var.k && this.l == e94Var.l && Objects.equals(this.m, e94Var.m) && Objects.equals(this.n, e94Var.n) && this.o == e94Var.o && this.p == e94Var.p) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode = Objects.hashCode(this.f);
        int hashCode2 = Objects.hashCode(this.g);
        int hashCode3 = Objects.hashCode(this.i);
        int hashCode4 = Objects.hashCode(this.m);
        int hashCode5 = Objects.hashCode(this.n);
        return Objects.hashCode(this.p) + ((((hashCode5 + ((hashCode4 + ((((((((hashCode3 + ((((hashCode2 + ((hashCode + (((((((((((Objects.hashCode(this.q) * 31) + ((int) this.a)) * 31) + ((int) this.b)) * 31) + this.c) * 31) + this.d) * 31) + this.e) * 31)) * 31)) * 31) + this.h) * 31)) * 31) + this.j) * 31) + this.k) * 31) + this.l) * 31)) * 31)) * 31) + this.o) * 31);
    }
}
