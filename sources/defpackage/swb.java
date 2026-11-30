package defpackage;

import java.util.Arrays;
public final class swb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final kk1 a;
    public final c08 b;
    public jv5 d;
    public nwb i;
    public final mwb j;
    public final lwb k;
    public final hwb l;
    public final jwb m;
    public final iwb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public izb c = izb.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public swb(kk1 kk1Var, c08 c08Var) {
        ?? nwbVar = new nwb(2);
        nwbVar.m = new fy();
        this.j = nwbVar;
        this.k = new nwb(3);
        this.l = new jv5(5, (byte) 2);
        this.m = new jwb();
        this.n = new iwb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = kk1Var;
        this.b = c08Var;
    }

    public final void a(izb izbVar) {
        this.a.a();
        this.c = izbVar;
    }

    public final void b(String str) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swb.c(java.lang.Character, boolean):int[]");
    }

    public final nwb d(boolean z) {
        nwb nwbVar;
        if (z) {
            nwbVar = this.j;
            nwbVar.B();
        } else {
            nwbVar = this.k;
            nwbVar.s();
        }
        this.i = nwbVar;
        return nwbVar;
    }

    public final void e() {
        jv5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(jv5 jv5Var) {
        if (!this.e) {
            this.d = jv5Var;
            this.e = true;
            int i = jv5Var.b;
            if (i == 2) {
                this.o = ((mwb) jv5Var).e;
                return;
            } else if (i == 3 && ((lwb) jv5Var).m != null) {
                c08 c08Var = this.b;
                if (c08Var.size() < 0) {
                    kk1 kk1Var = this.a;
                    oj5 oj5Var = new oj5();
                    oj5Var.b = kk1Var.f + kk1Var.e;
                    oj5Var.c = "Attributes incorrectly present on end tag";
                    c08Var.add(oj5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        kr5.i("There is an unread token pending!");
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
        nwb nwbVar = this.i;
        if (nwbVar.g != null) {
            nwbVar.A();
        }
        g(this.i);
    }

    public final void l(izb izbVar) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{izbVar}));
        }
    }

    public final void m(izb izbVar) {
        c08 c08Var = this.b;
        if (c08Var.size() < 0) {
            kk1 kk1Var = this.a;
            c08Var.add(new oj5(kk1Var.f + kk1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(kk1Var.i()), izbVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
