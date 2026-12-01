package defpackage;

import java.util.Arrays;
public final class fzb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final wk1 a;
    public final n28 b;
    public lx5 d;
    public azb i;
    public final zyb j;
    public final yyb k;
    public final uyb l;
    public final wyb m;
    public final vyb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public v1c c = v1c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public fzb(wk1 wk1Var, n28 n28Var) {
        ?? azbVar = new azb(2);
        azbVar.m = new ry();
        this.j = azbVar;
        this.k = new azb(3);
        this.l = new lx5(5, (byte) 2);
        this.m = new wyb();
        this.n = new vyb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = wk1Var;
        this.b = n28Var;
    }

    public final void a(v1c v1cVar) {
        this.a.a();
        this.c = v1cVar;
    }

    public final void b(String str) {
        n28 n28Var = this.b;
        if (n28Var.size() < 0) {
            wk1 wk1Var = this.a;
            n28Var.add(new ql5(wk1Var.f + wk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzb.c(java.lang.Character, boolean):int[]");
    }

    public final azb d(boolean z) {
        azb azbVar;
        if (z) {
            azbVar = this.j;
            azbVar.B();
        } else {
            azbVar = this.k;
            azbVar.s();
        }
        this.i = azbVar;
        return azbVar;
    }

    public final void e() {
        lx5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(lx5 lx5Var) {
        if (!this.e) {
            this.d = lx5Var;
            this.e = true;
            int i = lx5Var.b;
            if (i == 2) {
                this.o = ((zyb) lx5Var).e;
                return;
            } else if (i == 3 && ((yyb) lx5Var).m != null) {
                n28 n28Var = this.b;
                if (n28Var.size() < 0) {
                    wk1 wk1Var = this.a;
                    ql5 ql5Var = new ql5();
                    ql5Var.b = wk1Var.f + wk1Var.e;
                    ql5Var.c = "Attributes incorrectly present on end tag";
                    n28Var.add(ql5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ue6.j("There is an unread token pending!");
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
        azb azbVar = this.i;
        if (azbVar.g != null) {
            azbVar.A();
        }
        g(this.i);
    }

    public final void l(v1c v1cVar) {
        n28 n28Var = this.b;
        if (n28Var.size() < 0) {
            wk1 wk1Var = this.a;
            n28Var.add(new ql5(wk1Var.f + wk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{v1cVar}));
        }
    }

    public final void m(v1c v1cVar) {
        n28 n28Var = this.b;
        if (n28Var.size() < 0) {
            wk1 wk1Var = this.a;
            n28Var.add(new ql5(wk1Var.f + wk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(wk1Var.i()), v1cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
