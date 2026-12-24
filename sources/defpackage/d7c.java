package defpackage;

import java.util.Arrays;
public final class d7c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final rl1 a;
    public final n88 b;
    public j16 d;
    public y6c i;
    public final x6c j;
    public final w6c k;
    public final s6c l;
    public final u6c m;
    public final t6c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public t9c c = t9c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public d7c(rl1 rl1Var, n88 n88Var) {
        ?? y6cVar = new y6c(2);
        y6cVar.m = new pz();
        this.j = y6cVar;
        this.k = new y6c(3);
        this.l = new j16(5, (byte) 2);
        this.m = new u6c();
        this.n = new t6c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = rl1Var;
        this.b = n88Var;
    }

    public final void a(t9c t9cVar) {
        this.a.a();
        this.c = t9cVar;
    }

    public final void b(String str) {
        n88 n88Var = this.b;
        if (n88Var.size() < 0) {
            rl1 rl1Var = this.a;
            n88Var.add(new mp5(rl1Var.f + rl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d7c.c(java.lang.Character, boolean):int[]");
    }

    public final y6c d(boolean z) {
        y6c y6cVar;
        if (z) {
            y6cVar = this.j;
            y6cVar.B();
        } else {
            y6cVar = this.k;
            y6cVar.s();
        }
        this.i = y6cVar;
        return y6cVar;
    }

    public final void e() {
        j16.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(j16 j16Var) {
        if (!this.e) {
            this.d = j16Var;
            this.e = true;
            int i = j16Var.b;
            if (i == 2) {
                this.o = ((x6c) j16Var).e;
                return;
            } else if (i == 3 && ((w6c) j16Var).m != null) {
                n88 n88Var = this.b;
                if (n88Var.size() < 0) {
                    rl1 rl1Var = this.a;
                    mp5 mp5Var = new mp5();
                    mp5Var.b = rl1Var.f + rl1Var.e;
                    mp5Var.c = "Attributes incorrectly present on end tag";
                    n88Var.add(mp5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        vi6.i("There is an unread token pending!");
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
        y6c y6cVar = this.i;
        if (y6cVar.g != null) {
            y6cVar.A();
        }
        g(this.i);
    }

    public final void l(t9c t9cVar) {
        n88 n88Var = this.b;
        if (n88Var.size() < 0) {
            rl1 rl1Var = this.a;
            n88Var.add(new mp5(rl1Var.f + rl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{t9cVar}));
        }
    }

    public final void m(t9c t9cVar) {
        n88 n88Var = this.b;
        if (n88Var.size() < 0) {
            rl1 rl1Var = this.a;
            n88Var.add(new mp5(rl1Var.f + rl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(rl1Var.i()), t9cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
