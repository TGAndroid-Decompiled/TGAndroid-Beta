package defpackage;

import java.util.Arrays;
public final class q2c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final ul1 a;
    public final a68 b;
    public zz5 d;
    public l2c i;
    public final k2c j;
    public final j2c k;
    public final f2c l;
    public final h2c m;
    public final g2c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public g5c c = g5c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public q2c(ul1 ul1Var, a68 a68Var) {
        ?? l2cVar = new l2c(2);
        l2cVar.m = new qz();
        this.j = l2cVar;
        this.k = new l2c(3);
        this.l = new zz5(5, (byte) 2);
        this.m = new h2c();
        this.n = new g2c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = a68Var;
    }

    public final void a(g5c g5cVar) {
        this.a.a();
        this.c = g5cVar;
    }

    public final void b(String str) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q2c.c(java.lang.Character, boolean):int[]");
    }

    public final l2c d(boolean z) {
        l2c l2cVar;
        if (z) {
            l2cVar = this.j;
            l2cVar.B();
        } else {
            l2cVar = this.k;
            l2cVar.s();
        }
        this.i = l2cVar;
        return l2cVar;
    }

    public final void e() {
        zz5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(zz5 zz5Var) {
        if (!this.e) {
            this.d = zz5Var;
            this.e = true;
            int i = zz5Var.b;
            if (i == 2) {
                this.o = ((k2c) zz5Var).e;
                return;
            } else if (i == 3 && ((j2c) zz5Var).m != null) {
                a68 a68Var = this.b;
                if (a68Var.size() < 0) {
                    ul1 ul1Var = this.a;
                    co5 co5Var = new co5();
                    co5Var.b = ul1Var.f + ul1Var.e;
                    co5Var.c = "Attributes incorrectly present on end tag";
                    a68Var.add(co5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        jh6.j("There is an unread token pending!");
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
            return;
        }
        StringBuilder sb = this.g;
        if (sb.length() == 0) {
            sb.append(this.f);
        }
        sb.append(str);
    }

    public final void i() {
        g(this.n);
    }

    public final void j() {
        g(this.m);
    }

    public final void k() {
        l2c l2cVar = this.i;
        if (l2cVar.g != null) {
            l2cVar.A();
        }
        g(this.i);
    }

    public final void l(g5c g5cVar) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{g5cVar}));
        }
    }

    public final void m(g5c g5cVar) {
        a68 a68Var = this.b;
        if (a68Var.size() < 0) {
            ul1 ul1Var = this.a;
            a68Var.add(new co5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), g5cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
