package defpackage;

import java.util.Arrays;
public final class p1c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final jl1 a;
    public final m48 b;
    public qy5 d;
    public k1c i;
    public final j1c j;
    public final i1c k;
    public final e1c l;
    public final g1c m;
    public final f1c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public f4c c = f4c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public p1c(jl1 jl1Var, m48 m48Var) {
        ?? k1cVar = new k1c(2);
        k1cVar.m = new fz();
        this.j = k1cVar;
        this.k = new k1c(3);
        this.l = new qy5(5, (byte) 2);
        this.m = new g1c();
        this.n = new f1c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = jl1Var;
        this.b = m48Var;
    }

    public final void a(f4c f4cVar) {
        this.a.a();
        this.c = f4cVar;
    }

    public final void b(String str) {
        m48 m48Var = this.b;
        if (m48Var.size() < 0) {
            jl1 jl1Var = this.a;
            m48Var.add(new sm5(jl1Var.f + jl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p1c.c(java.lang.Character, boolean):int[]");
    }

    public final k1c d(boolean z) {
        k1c k1cVar;
        if (z) {
            k1cVar = this.j;
            k1cVar.B();
        } else {
            k1cVar = this.k;
            k1cVar.s();
        }
        this.i = k1cVar;
        return k1cVar;
    }

    public final void e() {
        qy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(qy5 qy5Var) {
        if (!this.e) {
            this.d = qy5Var;
            this.e = true;
            int i = qy5Var.b;
            if (i == 2) {
                this.o = ((j1c) qy5Var).e;
                return;
            } else if (i == 3 && ((i1c) qy5Var).m != null) {
                m48 m48Var = this.b;
                if (m48Var.size() < 0) {
                    jl1 jl1Var = this.a;
                    sm5 sm5Var = new sm5();
                    sm5Var.b = jl1Var.f + jl1Var.e;
                    sm5Var.c = "Attributes incorrectly present on end tag";
                    m48Var.add(sm5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        zf6.i("There is an unread token pending!");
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
        k1c k1cVar = this.i;
        if (k1cVar.g != null) {
            k1cVar.A();
        }
        g(this.i);
    }

    public final void l(f4c f4cVar) {
        m48 m48Var = this.b;
        if (m48Var.size() < 0) {
            jl1 jl1Var = this.a;
            m48Var.add(new sm5(jl1Var.f + jl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{f4cVar}));
        }
    }

    public final void m(f4c f4cVar) {
        m48 m48Var = this.b;
        if (m48Var.size() < 0) {
            jl1 jl1Var = this.a;
            m48Var.add(new sm5(jl1Var.f + jl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(jl1Var.i()), f4cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
