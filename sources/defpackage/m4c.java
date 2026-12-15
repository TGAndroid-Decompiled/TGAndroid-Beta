package defpackage;

import java.util.Arrays;
public final class m4c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final ul1 a;
    public final u68 b;
    public w06 d;
    public g4c i;
    public final f4c j;
    public final e4c k;
    public final a4c l;
    public final c4c m;
    public final b4c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public c7c c = c7c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public m4c(ul1 ul1Var, u68 u68Var) {
        ?? g4cVar = new g4c(2);
        g4cVar.m = new pz();
        this.j = g4cVar;
        this.k = new g4c(3);
        this.l = new w06(5, (byte) 2);
        this.m = new c4c();
        this.n = new b4c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = u68Var;
    }

    public final void a(c7c c7cVar) {
        this.a.a();
        this.c = c7cVar;
    }

    public final void b(String str) {
        u68 u68Var = this.b;
        if (u68Var.size() < 0) {
            ul1 ul1Var = this.a;
            u68Var.add(new zo5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m4c.c(java.lang.Character, boolean):int[]");
    }

    public final g4c d(boolean z) {
        g4c g4cVar;
        if (z) {
            g4cVar = this.j;
            g4cVar.B();
        } else {
            g4cVar = this.k;
            g4cVar.s();
        }
        this.i = g4cVar;
        return g4cVar;
    }

    public final void e() {
        w06.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(w06 w06Var) {
        if (!this.e) {
            this.d = w06Var;
            this.e = true;
            int i = w06Var.b;
            if (i == 2) {
                this.o = ((f4c) w06Var).e;
                return;
            } else if (i == 3 && ((e4c) w06Var).m != null) {
                u68 u68Var = this.b;
                if (u68Var.size() < 0) {
                    ul1 ul1Var = this.a;
                    zo5 zo5Var = new zo5();
                    zo5Var.b = ul1Var.f + ul1Var.e;
                    zo5Var.c = "Attributes incorrectly present on end tag";
                    u68Var.add(zo5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        hi6.j("There is an unread token pending!");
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
        g4c g4cVar = this.i;
        if (g4cVar.g != null) {
            g4cVar.A();
        }
        g(this.i);
    }

    public final void l(c7c c7cVar) {
        u68 u68Var = this.b;
        if (u68Var.size() < 0) {
            ul1 ul1Var = this.a;
            u68Var.add(new zo5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{c7cVar}));
        }
    }

    public final void m(c7c c7cVar) {
        u68 u68Var = this.b;
        if (u68Var.size() < 0) {
            ul1 ul1Var = this.a;
            u68Var.add(new zo5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), c7cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
