package defpackage;

import java.util.Arrays;
public final class rdc {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final mn1 a;
    public final zd8 b;
    public g76 d;
    public mdc i;
    public final ldc j;
    public final kdc k;
    public final gdc l;
    public final idc m;
    public final hdc n;
    public String o;
    public final int[] p;
    public final int[] q;
    public hgc c = hgc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public rdc(mn1 mn1Var, zd8 zd8Var) {
        ?? mdcVar = new mdc(2);
        mdcVar.m = new w00();
        this.j = mdcVar;
        this.k = new mdc(3);
        this.l = new g76(5, (byte) 2);
        this.m = new idc();
        this.n = new hdc();
        this.p = new int[1];
        this.q = new int[2];
        this.a = mn1Var;
        this.b = zd8Var;
    }

    public final void a(hgc hgcVar) {
        this.a.a();
        this.c = hgcVar;
    }

    public final void b(String str) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rdc.c(java.lang.Character, boolean):int[]");
    }

    public final mdc d(boolean z) {
        mdc mdcVar;
        if (z) {
            mdcVar = this.j;
            mdcVar.B();
        } else {
            mdcVar = this.k;
            mdcVar.s();
        }
        this.i = mdcVar;
        return mdcVar;
    }

    public final void e() {
        g76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(g76 g76Var) {
        if (!this.e) {
            this.d = g76Var;
            this.e = true;
            int i = g76Var.b;
            if (i == 2) {
                this.o = ((ldc) g76Var).e;
                return;
            } else if (i == 3 && ((kdc) g76Var).m != null) {
                zd8 zd8Var = this.b;
                if (zd8Var.size() < 0) {
                    mn1 mn1Var = this.a;
                    wu5 wu5Var = new wu5();
                    wu5Var.b = mn1Var.f + mn1Var.e;
                    wu5Var.c = "Attributes incorrectly present on end tag";
                    zd8Var.add(wu5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        to6.k("There is an unread token pending!");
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
        mdc mdcVar = this.i;
        if (mdcVar.g != null) {
            mdcVar.A();
        }
        g(this.i);
    }

    public final void l(hgc hgcVar) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{hgcVar}));
        }
    }

    public final void m(hgc hgcVar) {
        zd8 zd8Var = this.b;
        if (zd8Var.size() < 0) {
            mn1 mn1Var = this.a;
            zd8Var.add(new wu5(mn1Var.f + mn1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(mn1Var.i()), hgcVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
