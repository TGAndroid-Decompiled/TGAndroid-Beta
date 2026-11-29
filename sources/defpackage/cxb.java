package defpackage;

import java.util.Arrays;
public final class cxb {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final il1 a;
    public final o08 b;
    public ew5 d;
    public xwb i;
    public final wwb j;
    public final vwb k;
    public final rwb l;
    public final twb m;
    public final swb n;
    public String o;
    public final int[] p;
    public final int[] q;
    public szb c = szb.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public cxb(il1 il1Var, o08 o08Var) {
        ?? xwbVar = new xwb(2);
        xwbVar.m = new fz();
        this.j = xwbVar;
        this.k = new xwb(3);
        this.l = new ew5(5, (byte) 2);
        this.m = new twb();
        this.n = new swb();
        this.p = new int[1];
        this.q = new int[2];
        this.a = il1Var;
        this.b = o08Var;
    }

    public final void a(szb szbVar) {
        this.a.a();
        this.c = szbVar;
    }

    public final void b(String str) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cxb.c(java.lang.Character, boolean):int[]");
    }

    public final xwb d(boolean z) {
        xwb xwbVar;
        if (z) {
            xwbVar = this.j;
            xwbVar.B();
        } else {
            xwbVar = this.k;
            xwbVar.s();
        }
        this.i = xwbVar;
        return xwbVar;
    }

    public final void e() {
        ew5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(ew5 ew5Var) {
        if (!this.e) {
            this.d = ew5Var;
            this.e = true;
            int i = ew5Var.b;
            if (i == 2) {
                this.o = ((wwb) ew5Var).e;
                return;
            } else if (i == 3 && ((vwb) ew5Var).m != null) {
                o08 o08Var = this.b;
                if (o08Var.size() < 0) {
                    il1 il1Var = this.a;
                    jk5 jk5Var = new jk5();
                    jk5Var.b = il1Var.f + il1Var.e;
                    jk5Var.c = "Attributes incorrectly present on end tag";
                    o08Var.add(jk5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        no5.i("There is an unread token pending!");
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
        xwb xwbVar = this.i;
        if (xwbVar.g != null) {
            xwbVar.A();
        }
        g(this.i);
    }

    public final void l(szb szbVar) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{szbVar}));
        }
    }

    public final void m(szb szbVar) {
        o08 o08Var = this.b;
        if (o08Var.size() < 0) {
            il1 il1Var = this.a;
            o08Var.add(new jk5(il1Var.f + il1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(il1Var.i()), szbVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
