package defpackage;

import java.util.Arrays;
public final class hzb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final wk1 a;
    public final o28 b;
    public kx5 d;
    public czb i;
    public final bzb j;
    public final azb k;
    public final wyb l;
    public final yyb m;
    public final xyb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public x1c c = x1c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public hzb(wk1 wk1Var, o28 o28Var) {
        ?? czbVar = new czb(2);
        czbVar.m = new ry();
        this.j = czbVar;
        this.k = new czb(3);
        this.l = new kx5(5, (byte) 2);
        this.m = new yyb();
        this.n = new xyb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = wk1Var;
        this.b = o28Var;
    }

    public final void a(x1c x1cVar) {
        this.a.a();
        this.c = x1cVar;
    }

    public final void b(String str) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hzb.c(java.lang.Character, boolean):int[]");
    }

    public final czb d(boolean z) {
        czb czbVar;
        if (z) {
            czbVar = this.j;
            czbVar.B();
        } else {
            czbVar = this.k;
            czbVar.s();
        }
        this.i = czbVar;
        return czbVar;
    }

    public final void e() {
        kx5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(kx5 kx5Var) {
        if (!this.e) {
            this.d = kx5Var;
            this.e = true;
            int i = kx5Var.b;
            if (i == 2) {
                this.o = ((bzb) kx5Var).e;
                return;
            } else if (i == 3 && ((azb) kx5Var).m != null) {
                o28 o28Var = this.b;
                if (o28Var.size() < 0) {
                    wk1 wk1Var = this.a;
                    pl5 pl5Var = new pl5();
                    pl5Var.b = wk1Var.f + wk1Var.e;
                    pl5Var.c = "Attributes incorrectly present on end tag";
                    o28Var.add(pl5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        te6.i("There is an unread token pending!");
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
        czb czbVar = this.i;
        if (czbVar.g != null) {
            czbVar.A();
        }
        g(this.i);
    }

    public final void l(x1c x1cVar) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{x1cVar}));
        }
    }

    public final void m(x1c x1cVar) {
        o28 o28Var = this.b;
        if (o28Var.size() < 0) {
            wk1 wk1Var = this.a;
            o28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(wk1Var.i()), x1cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
