package defpackage;

import java.util.Arrays;
public final class eyd {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final in1 a;
    public final ue8 b;
    public b76 d;
    public zxd i;
    public final yxd j;
    public final xxd k;
    public final txd l;
    public final vxd m;
    public final uxd n;
    public String o;
    public final int[] p;
    public final int[] q;
    public u0e c = u0e.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public eyd(in1 in1Var, ue8 ue8Var) {
        ?? zxdVar = new zxd(2);
        zxdVar.m = new u00();
        this.j = zxdVar;
        this.k = new zxd(3);
        this.l = new b76(5, (byte) 2);
        this.m = new vxd();
        this.n = new uxd();
        this.p = new int[1];
        this.q = new int[2];
        this.a = in1Var;
        this.b = ue8Var;
    }

    public final void a(u0e u0eVar) {
        this.a.a();
        this.c = u0eVar;
    }

    public final void b(String str) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eyd.c(java.lang.Character, boolean):int[]");
    }

    public final zxd d(boolean z) {
        zxd zxdVar;
        if (z) {
            zxdVar = this.j;
            zxdVar.B();
        } else {
            zxdVar = this.k;
            zxdVar.s();
        }
        this.i = zxdVar;
        return zxdVar;
    }

    public final void e() {
        b76.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(b76 b76Var) {
        if (!this.e) {
            this.d = b76Var;
            this.e = true;
            int i = b76Var.b;
            if (i == 2) {
                this.o = ((yxd) b76Var).e;
                return;
            } else if (i == 3 && ((xxd) b76Var).m != null) {
                ue8 ue8Var = this.b;
                if (ue8Var.size() < 0) {
                    in1 in1Var = this.a;
                    ru5 ru5Var = new ru5();
                    ru5Var.b = in1Var.f + in1Var.e;
                    ru5Var.c = "Attributes incorrectly present on end tag";
                    ue8Var.add(ru5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        po6.j("There is an unread token pending!");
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
        zxd zxdVar = this.i;
        if (zxdVar.g != null) {
            zxdVar.A();
        }
        g(this.i);
    }

    public final void l(u0e u0eVar) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{u0eVar}));
        }
    }

    public final void m(u0e u0eVar) {
        ue8 ue8Var = this.b;
        if (ue8Var.size() < 0) {
            in1 in1Var = this.a;
            ue8Var.add(new ru5(in1Var.f + in1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(in1Var.i()), u0eVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
