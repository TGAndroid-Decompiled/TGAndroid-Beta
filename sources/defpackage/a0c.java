package defpackage;

import java.util.Arrays;
public final class a0c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final jl1 a;
    public final e38 b;
    public fy5 d;
    public vzb i;
    public final uzb j;
    public final tzb k;
    public final pzb l;
    public final rzb m;
    public final qzb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public q2c c = q2c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public a0c(jl1 jl1Var, e38 e38Var) {
        ?? vzbVar = new vzb(2);
        vzbVar.m = new ez();
        this.j = vzbVar;
        this.k = new vzb(3);
        this.l = new fy5(5, (byte) 2);
        this.m = new rzb();
        this.n = new qzb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = jl1Var;
        this.b = e38Var;
    }

    public final void a(q2c q2cVar) {
        this.a.a();
        this.c = q2cVar;
    }

    public final void b(String str) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0c.c(java.lang.Character, boolean):int[]");
    }

    public final vzb d(boolean z) {
        vzb vzbVar;
        if (z) {
            vzbVar = this.j;
            vzbVar.B();
        } else {
            vzbVar = this.k;
            vzbVar.s();
        }
        this.i = vzbVar;
        return vzbVar;
    }

    public final void e() {
        fy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(fy5 fy5Var) {
        if (!this.e) {
            this.d = fy5Var;
            this.e = true;
            int i = fy5Var.b;
            if (i == 2) {
                this.o = ((uzb) fy5Var).e;
                return;
            } else if (i == 3 && ((tzb) fy5Var).m != null) {
                e38 e38Var = this.b;
                if (e38Var.size() < 0) {
                    jl1 jl1Var = this.a;
                    km5 km5Var = new km5();
                    km5Var.b = jl1Var.f + jl1Var.e;
                    km5Var.c = "Attributes incorrectly present on end tag";
                    e38Var.add(km5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        of6.i("There is an unread token pending!");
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
        vzb vzbVar = this.i;
        if (vzbVar.g != null) {
            vzbVar.A();
        }
        g(this.i);
    }

    public final void l(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{q2cVar}));
        }
    }

    public final void m(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            jl1 jl1Var = this.a;
            e38Var.add(new km5(jl1Var.f + jl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(jl1Var.i()), q2cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
