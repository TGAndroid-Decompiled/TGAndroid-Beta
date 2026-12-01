package defpackage;

import java.util.Arrays;
public final class czb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final wk1 a;
    public final k28 b;
    public kx5 d;
    public xyb i;
    public final wyb j;
    public final vyb k;
    public final ryb l;
    public final tyb m;
    public final syb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public s1c c = s1c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public czb(wk1 wk1Var, k28 k28Var) {
        ?? xybVar = new xyb(2);
        xybVar.m = new ry();
        this.j = xybVar;
        this.k = new xyb(3);
        this.l = new kx5(5, (byte) 2);
        this.m = new tyb();
        this.n = new syb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = wk1Var;
        this.b = k28Var;
    }

    public final void a(s1c s1cVar) {
        this.a.a();
        this.c = s1cVar;
    }

    public final void b(String str) {
        k28 k28Var = this.b;
        if (k28Var.size() < 0) {
            wk1 wk1Var = this.a;
            k28Var.add(new pl5(wk1Var.f + wk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.czb.c(java.lang.Character, boolean):int[]");
    }

    public final xyb d(boolean z) {
        xyb xybVar;
        if (z) {
            xybVar = this.j;
            xybVar.B();
        } else {
            xybVar = this.k;
            xybVar.s();
        }
        this.i = xybVar;
        return xybVar;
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
                this.o = ((wyb) kx5Var).e;
                return;
            } else if (i == 3 && ((vyb) kx5Var).m != null) {
                k28 k28Var = this.b;
                if (k28Var.size() < 0) {
                    wk1 wk1Var = this.a;
                    pl5 pl5Var = new pl5();
                    pl5Var.b = wk1Var.f + wk1Var.e;
                    pl5Var.c = "Attributes incorrectly present on end tag";
                    k28Var.add(pl5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        te6.j("There is an unread token pending!");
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
        xyb xybVar = this.i;
        if (xybVar.g != null) {
            xybVar.A();
        }
        g(this.i);
    }

    public final void l(s1c s1cVar) {
        k28 k28Var = this.b;
        if (k28Var.size() < 0) {
            wk1 wk1Var = this.a;
            k28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{s1cVar}));
        }
    }

    public final void m(s1c s1cVar) {
        k28 k28Var = this.b;
        if (k28Var.size() < 0) {
            wk1 wk1Var = this.a;
            k28Var.add(new pl5(wk1Var.f + wk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(wk1Var.i()), s1cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
