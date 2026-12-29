package defpackage;

import java.util.Arrays;
public final class gse {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final yl1 a;
    public final s88 b;
    public k16 d;
    public bse i;
    public final ase j;
    public final zre k;
    public final vre l;
    public final xre m;
    public final wre n;
    public String o;
    public final int[] p;
    public final int[] q;
    public wue c = wue.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public gse(yl1 yl1Var, s88 s88Var) {
        ?? bseVar = new bse(2);
        bseVar.m = new f00();
        this.j = bseVar;
        this.k = new bse(3);
        this.l = new k16(5, (byte) 2);
        this.m = new xre();
        this.n = new wre();
        this.p = new int[1];
        this.q = new int[2];
        this.a = yl1Var;
        this.b = s88Var;
    }

    public final void a(wue wueVar) {
        this.a.a();
        this.c = wueVar;
    }

    public final void b(String str) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gse.c(java.lang.Character, boolean):int[]");
    }

    public final bse d(boolean z) {
        bse bseVar;
        if (z) {
            bseVar = this.j;
            bseVar.B();
        } else {
            bseVar = this.k;
            bseVar.s();
        }
        this.i = bseVar;
        return bseVar;
    }

    public final void e() {
        k16.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(k16 k16Var) {
        if (!this.e) {
            this.d = k16Var;
            this.e = true;
            int i = k16Var.b;
            if (i == 2) {
                this.o = ((ase) k16Var).e;
                return;
            } else if (i == 3 && ((zre) k16Var).m != null) {
                s88 s88Var = this.b;
                if (s88Var.size() < 0) {
                    yl1 yl1Var = this.a;
                    ep5 ep5Var = new ep5();
                    ep5Var.b = yl1Var.f + yl1Var.e;
                    ep5Var.c = "Attributes incorrectly present on end tag";
                    s88Var.add(ep5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ej6.j("There is an unread token pending!");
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
        bse bseVar = this.i;
        if (bseVar.g != null) {
            bseVar.A();
        }
        g(this.i);
    }

    public final void l(wue wueVar) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{wueVar}));
        }
    }

    public final void m(wue wueVar) {
        s88 s88Var = this.b;
        if (s88Var.size() < 0) {
            yl1 yl1Var = this.a;
            s88Var.add(new ep5(yl1Var.f + yl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(yl1Var.i()), wueVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
