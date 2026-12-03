package defpackage;

import java.util.Arrays;
public final class a0c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final kl1 a;
    public final e38 b;
    public gy5 d;
    public uzb i;
    public final tzb j;
    public final szb k;
    public final ozb l;
    public final qzb m;
    public final pzb n;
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

    public a0c(kl1 kl1Var, e38 e38Var) {
        ?? uzbVar = new uzb(2);
        uzbVar.m = new fz();
        this.j = uzbVar;
        this.k = new uzb(3);
        this.l = new gy5(5, (byte) 2);
        this.m = new qzb();
        this.n = new pzb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = kl1Var;
        this.b = e38Var;
    }

    public final void a(q2c q2cVar) {
        this.a.a();
        this.c = q2cVar;
    }

    public final void b(String str) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            kl1 kl1Var = this.a;
            e38Var.add(new lm5(kl1Var.f + kl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a0c.c(java.lang.Character, boolean):int[]");
    }

    public final uzb d(boolean z) {
        uzb uzbVar;
        if (z) {
            uzbVar = this.j;
            uzbVar.B();
        } else {
            uzbVar = this.k;
            uzbVar.s();
        }
        this.i = uzbVar;
        return uzbVar;
    }

    public final void e() {
        gy5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(gy5 gy5Var) {
        if (!this.e) {
            this.d = gy5Var;
            this.e = true;
            int i = gy5Var.b;
            if (i == 2) {
                this.o = ((tzb) gy5Var).e;
                return;
            } else if (i == 3 && ((szb) gy5Var).m != null) {
                e38 e38Var = this.b;
                if (e38Var.size() < 0) {
                    kl1 kl1Var = this.a;
                    lm5 lm5Var = new lm5();
                    lm5Var.b = kl1Var.f + kl1Var.e;
                    lm5Var.c = "Attributes incorrectly present on end tag";
                    e38Var.add(lm5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        pf6.i("There is an unread token pending!");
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
        uzb uzbVar = this.i;
        if (uzbVar.g != null) {
            uzbVar.A();
        }
        g(this.i);
    }

    public final void l(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            kl1 kl1Var = this.a;
            e38Var.add(new lm5(kl1Var.f + kl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{q2cVar}));
        }
    }

    public final void m(q2c q2cVar) {
        e38 e38Var = this.b;
        if (e38Var.size() < 0) {
            kl1 kl1Var = this.a;
            e38Var.add(new lm5(kl1Var.f + kl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(kl1Var.i()), q2cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
