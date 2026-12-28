package defpackage;

import java.util.Arrays;
public final class fpe {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final xl1 a;
    public final a78 b;
    public j16 d;
    public ape i;
    public final zoe j;
    public final yoe k;
    public final uoe l;
    public final woe m;
    public final voe n;
    public String o;
    public final int[] p;
    public final int[] q;
    public vre c = vre.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public fpe(xl1 xl1Var, a78 a78Var) {
        ?? apeVar = new ape(2);
        apeVar.m = new f00();
        this.j = apeVar;
        this.k = new ape(3);
        this.l = new j16(5, (byte) 2);
        this.m = new woe();
        this.n = new voe();
        this.p = new int[1];
        this.q = new int[2];
        this.a = xl1Var;
        this.b = a78Var;
    }

    public final void a(vre vreVar) {
        this.a.a();
        this.c = vreVar;
    }

    public final void b(String str) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fpe.c(java.lang.Character, boolean):int[]");
    }

    public final ape d(boolean z) {
        ape apeVar;
        if (z) {
            apeVar = this.j;
            apeVar.B();
        } else {
            apeVar = this.k;
            apeVar.s();
        }
        this.i = apeVar;
        return apeVar;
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
                this.o = ((zoe) j16Var).e;
                return;
            } else if (i == 3 && ((yoe) j16Var).m != null) {
                a78 a78Var = this.b;
                if (a78Var.size() < 0) {
                    xl1 xl1Var = this.a;
                    cp5 cp5Var = new cp5();
                    cp5Var.b = xl1Var.f + xl1Var.e;
                    cp5Var.c = "Attributes incorrectly present on end tag";
                    a78Var.add(cp5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ji6.l("There is an unread token pending!");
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
        ape apeVar = this.i;
        if (apeVar.g != null) {
            apeVar.A();
        }
        g(this.i);
    }

    public final void l(vre vreVar) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{vreVar}));
        }
    }

    public final void m(vre vreVar) {
        a78 a78Var = this.b;
        if (a78Var.size() < 0) {
            xl1 xl1Var = this.a;
            a78Var.add(new cp5(xl1Var.f + xl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(xl1Var.i()), vreVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
