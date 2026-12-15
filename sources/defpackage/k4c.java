package defpackage;

import java.util.Arrays;
public final class k4c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final ul1 a;
    public final t68 b;
    public v06 d;
    public e4c i;
    public final d4c j;
    public final c4c k;
    public final y3c l;
    public final a4c m;
    public final z3c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public a7c c = a7c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public k4c(ul1 ul1Var, t68 t68Var) {
        ?? e4cVar = new e4c(2);
        e4cVar.m = new pz();
        this.j = e4cVar;
        this.k = new e4c(3);
        this.l = new v06(5, (byte) 2);
        this.m = new a4c();
        this.n = new z3c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = t68Var;
    }

    public final void a(a7c a7cVar) {
        this.a.a();
        this.c = a7cVar;
    }

    public final void b(String str) {
        t68 t68Var = this.b;
        if (t68Var.size() < 0) {
            ul1 ul1Var = this.a;
            t68Var.add(new yo5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k4c.c(java.lang.Character, boolean):int[]");
    }

    public final e4c d(boolean z) {
        e4c e4cVar;
        if (z) {
            e4cVar = this.j;
            e4cVar.B();
        } else {
            e4cVar = this.k;
            e4cVar.s();
        }
        this.i = e4cVar;
        return e4cVar;
    }

    public final void e() {
        v06.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(v06 v06Var) {
        if (!this.e) {
            this.d = v06Var;
            this.e = true;
            int i = v06Var.b;
            if (i == 2) {
                this.o = ((d4c) v06Var).e;
                return;
            } else if (i == 3 && ((c4c) v06Var).m != null) {
                t68 t68Var = this.b;
                if (t68Var.size() < 0) {
                    ul1 ul1Var = this.a;
                    yo5 yo5Var = new yo5();
                    yo5Var.b = ul1Var.f + ul1Var.e;
                    yo5Var.c = "Attributes incorrectly present on end tag";
                    t68Var.add(yo5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        gi6.j("There is an unread token pending!");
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
        e4c e4cVar = this.i;
        if (e4cVar.g != null) {
            e4cVar.A();
        }
        g(this.i);
    }

    public final void l(a7c a7cVar) {
        t68 t68Var = this.b;
        if (t68Var.size() < 0) {
            ul1 ul1Var = this.a;
            t68Var.add(new yo5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{a7cVar}));
        }
    }

    public final void m(a7c a7cVar) {
        t68 t68Var = this.b;
        if (t68Var.size() < 0) {
            ul1 ul1Var = this.a;
            t68Var.add(new yo5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), a7cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
