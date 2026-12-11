package defpackage;

import java.util.Arrays;
public final class k2c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final rl1 a;
    public final p58 b;
    public xz5 d;
    public f2c i;
    public final e2c j;
    public final d2c k;
    public final z1c l;
    public final b2c m;
    public final a2c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public a5c c = a5c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public k2c(rl1 rl1Var, p58 p58Var) {
        ?? f2cVar = new f2c(2);
        f2cVar.m = new oz();
        this.j = f2cVar;
        this.k = new f2c(3);
        this.l = new xz5(5, (byte) 2);
        this.m = new b2c();
        this.n = new a2c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = rl1Var;
        this.b = p58Var;
    }

    public final void a(a5c a5cVar) {
        this.a.a();
        this.c = a5cVar;
    }

    public final void b(String str) {
        p58 p58Var = this.b;
        if (p58Var.size() < 0) {
            rl1 rl1Var = this.a;
            p58Var.add(new bo5(rl1Var.f + rl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k2c.c(java.lang.Character, boolean):int[]");
    }

    public final f2c d(boolean z) {
        f2c f2cVar;
        if (z) {
            f2cVar = this.j;
            f2cVar.B();
        } else {
            f2cVar = this.k;
            f2cVar.s();
        }
        this.i = f2cVar;
        return f2cVar;
    }

    public final void e() {
        xz5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(xz5 xz5Var) {
        if (!this.e) {
            this.d = xz5Var;
            this.e = true;
            int i = xz5Var.b;
            if (i == 2) {
                this.o = ((e2c) xz5Var).e;
                return;
            } else if (i == 3 && ((d2c) xz5Var).m != null) {
                p58 p58Var = this.b;
                if (p58Var.size() < 0) {
                    rl1 rl1Var = this.a;
                    bo5 bo5Var = new bo5();
                    bo5Var.b = rl1Var.f + rl1Var.e;
                    bo5Var.c = "Attributes incorrectly present on end tag";
                    p58Var.add(bo5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ih6.i("There is an unread token pending!");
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
        f2c f2cVar = this.i;
        if (f2cVar.g != null) {
            f2cVar.A();
        }
        g(this.i);
    }

    public final void l(a5c a5cVar) {
        p58 p58Var = this.b;
        if (p58Var.size() < 0) {
            rl1 rl1Var = this.a;
            p58Var.add(new bo5(rl1Var.f + rl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{a5cVar}));
        }
    }

    public final void m(a5c a5cVar) {
        p58 p58Var = this.b;
        if (p58Var.size() < 0) {
            rl1 rl1Var = this.a;
            p58Var.add(new bo5(rl1Var.f + rl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(rl1Var.i()), a5cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
