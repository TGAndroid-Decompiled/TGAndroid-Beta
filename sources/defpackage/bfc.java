package defpackage;

import java.util.Arrays;
public final class bfc {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final on1 a;
    public final ze8 b;
    public j76 d;
    public wec i;
    public final vec j;
    public final uec k;
    public final qec l;
    public final sec m;
    public final rec n;
    public String o;
    public final int[] p;
    public final int[] q;
    public rhc c = rhc.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public bfc(on1 on1Var, ze8 ze8Var) {
        ?? wecVar = new wec(2);
        wecVar.m = new w00();
        this.j = wecVar;
        this.k = new wec(3);
        this.l = new j76(5, (byte) 2);
        this.m = new sec();
        this.n = new rec();
        this.p = new int[1];
        this.q = new int[2];
        this.a = on1Var;
        this.b = ze8Var;
    }

    public final void a(rhc rhcVar) {
        this.a.a();
        this.c = rhcVar;
    }

    public final void b(String str) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bfc.c(java.lang.Character, boolean):int[]");
    }

    public final wec d(boolean z) {
        wec wecVar;
        if (z) {
            wecVar = this.j;
            wecVar.B();
        } else {
            wecVar = this.k;
            wecVar.s();
        }
        this.i = wecVar;
        return wecVar;
    }

    public final void e() {
        j76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(j76 j76Var) {
        if (!this.e) {
            this.d = j76Var;
            this.e = true;
            int i = j76Var.b;
            if (i == 2) {
                this.o = ((vec) j76Var).e;
                return;
            } else if (i == 3 && ((uec) j76Var).m != null) {
                ze8 ze8Var = this.b;
                if (ze8Var.size() < 0) {
                    on1 on1Var = this.a;
                    av5 av5Var = new av5();
                    av5Var.b = on1Var.f + on1Var.e;
                    av5Var.c = "Attributes incorrectly present on end tag";
                    ze8Var.add(av5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        wo6.j("There is an unread token pending!");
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
        wec wecVar = this.i;
        if (wecVar.g != null) {
            wecVar.A();
        }
        g(this.i);
    }

    public final void l(rhc rhcVar) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{rhcVar}));
        }
    }

    public final void m(rhc rhcVar) {
        ze8 ze8Var = this.b;
        if (ze8Var.size() < 0) {
            on1 on1Var = this.a;
            ze8Var.add(new av5(on1Var.f + on1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(on1Var.i()), rhcVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
