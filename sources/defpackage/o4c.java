package defpackage;

import java.util.Arrays;
public final class o4c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final ul1 a;
    public final w68 b;
    public y06 d;
    public i4c i;
    public final h4c j;
    public final g4c k;
    public final c4c l;
    public final e4c m;
    public final d4c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public e7c c = e7c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public o4c(ul1 ul1Var, w68 w68Var) {
        ?? i4cVar = new i4c(2);
        i4cVar.m = new pz();
        this.j = i4cVar;
        this.k = new i4c(3);
        this.l = new y06(5, (byte) 2);
        this.m = new e4c();
        this.n = new d4c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = w68Var;
    }

    public final void a(e7c e7cVar) {
        this.a.a();
        this.c = e7cVar;
    }

    public final void b(String str) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o4c.c(java.lang.Character, boolean):int[]");
    }

    public final i4c d(boolean z) {
        i4c i4cVar;
        if (z) {
            i4cVar = this.j;
            i4cVar.B();
        } else {
            i4cVar = this.k;
            i4cVar.s();
        }
        this.i = i4cVar;
        return i4cVar;
    }

    public final void e() {
        y06.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(y06 y06Var) {
        if (!this.e) {
            this.d = y06Var;
            this.e = true;
            int i = y06Var.b;
            if (i == 2) {
                this.o = ((h4c) y06Var).e;
                return;
            } else if (i == 3 && ((g4c) y06Var).m != null) {
                w68 w68Var = this.b;
                if (w68Var.size() < 0) {
                    ul1 ul1Var = this.a;
                    bp5 bp5Var = new bp5();
                    bp5Var.b = ul1Var.f + ul1Var.e;
                    bp5Var.c = "Attributes incorrectly present on end tag";
                    w68Var.add(bp5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ji6.j("There is an unread token pending!");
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
        i4c i4cVar = this.i;
        if (i4cVar.g != null) {
            i4cVar.A();
        }
        g(this.i);
    }

    public final void l(e7c e7cVar) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{e7cVar}));
        }
    }

    public final void m(e7c e7cVar) {
        w68 w68Var = this.b;
        if (w68Var.size() < 0) {
            ul1 ul1Var = this.a;
            w68Var.add(new bp5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), e7cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
