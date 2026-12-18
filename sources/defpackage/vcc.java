package defpackage;

import java.util.Arrays;
public final class vcc {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final qm1 a;
    public final kd8 b;
    public b66 d;
    public qcc i;
    public final pcc j;
    public final occ k;
    public final kcc l;
    public final mcc m;
    public final lcc n;
    public String o;
    public final int[] p;
    public final int[] q;
    public lfc c = lfc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public vcc(qm1 qm1Var, kd8 kd8Var) {
        ?? qccVar = new qcc(2);
        qccVar.m = new uz();
        this.j = qccVar;
        this.k = new qcc(3);
        this.l = new b66(5, (byte) 2);
        this.m = new mcc();
        this.n = new lcc();
        this.p = new int[1];
        this.q = new int[2];
        this.a = qm1Var;
        this.b = kd8Var;
    }

    public final void a(lfc lfcVar) {
        this.a.a();
        this.c = lfcVar;
    }

    public final void b(String str) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vcc.c(java.lang.Character, boolean):int[]");
    }

    public final qcc d(boolean z) {
        qcc qccVar;
        if (z) {
            qccVar = this.j;
            qccVar.B();
        } else {
            qccVar = this.k;
            qccVar.s();
        }
        this.i = qccVar;
        return qccVar;
    }

    public final void e() {
        b66.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(b66 b66Var) {
        if (!this.e) {
            this.d = b66Var;
            this.e = true;
            int i = b66Var.b;
            if (i == 2) {
                this.o = ((pcc) b66Var).e;
                return;
            } else if (i == 3 && ((occ) b66Var).m != null) {
                kd8 kd8Var = this.b;
                if (kd8Var.size() < 0) {
                    qm1 qm1Var = this.a;
                    tt5 tt5Var = new tt5();
                    tt5Var.b = qm1Var.f + qm1Var.e;
                    tt5Var.c = "Attributes incorrectly present on end tag";
                    kd8Var.add(tt5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        nn6.k("There is an unread token pending!");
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
        qcc qccVar = this.i;
        if (qccVar.g != null) {
            qccVar.A();
        }
        g(this.i);
    }

    public final void l(lfc lfcVar) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{lfcVar}));
        }
    }

    public final void m(lfc lfcVar) {
        kd8 kd8Var = this.b;
        if (kd8Var.size() < 0) {
            qm1 qm1Var = this.a;
            kd8Var.add(new tt5(qm1Var.f + qm1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(qm1Var.i()), lfcVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
