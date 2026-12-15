package defpackage;

import java.util.Arrays;
public final class d4c {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final ul1 a;
    public final q68 b;
    public t06 d;
    public x3c i;
    public final w3c j;
    public final v3c k;
    public final r3c l;
    public final t3c m;
    public final s3c n;
    public String o;
    public final int[] p;
    public final int[] q;
    public t6c c = t6c.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public d4c(ul1 ul1Var, q68 q68Var) {
        ?? x3cVar = new x3c(2);
        x3cVar.m = new pz();
        this.j = x3cVar;
        this.k = new x3c(3);
        this.l = new t06(5, (byte) 2);
        this.m = new t3c();
        this.n = new s3c();
        this.p = new int[1];
        this.q = new int[2];
        this.a = ul1Var;
        this.b = q68Var;
    }

    public final void a(t6c t6cVar) {
        this.a.a();
        this.c = t6cVar;
    }

    public final void b(String str) {
        q68 q68Var = this.b;
        if (q68Var.size() < 0) {
            ul1 ul1Var = this.a;
            q68Var.add(new wo5(ul1Var.f + ul1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d4c.c(java.lang.Character, boolean):int[]");
    }

    public final x3c d(boolean z) {
        x3c x3cVar;
        if (z) {
            x3cVar = this.j;
            x3cVar.B();
        } else {
            x3cVar = this.k;
            x3cVar.s();
        }
        this.i = x3cVar;
        return x3cVar;
    }

    public final void e() {
        t06.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(t06 t06Var) {
        if (!this.e) {
            this.d = t06Var;
            this.e = true;
            int i = t06Var.b;
            if (i == 2) {
                this.o = ((w3c) t06Var).e;
                return;
            } else if (i == 3 && ((v3c) t06Var).m != null) {
                q68 q68Var = this.b;
                if (q68Var.size() < 0) {
                    ul1 ul1Var = this.a;
                    wo5 wo5Var = new wo5();
                    wo5Var.b = ul1Var.f + ul1Var.e;
                    wo5Var.c = "Attributes incorrectly present on end tag";
                    q68Var.add(wo5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        ei6.j("There is an unread token pending!");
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
        x3c x3cVar = this.i;
        if (x3cVar.g != null) {
            x3cVar.A();
        }
        g(this.i);
    }

    public final void l(t6c t6cVar) {
        q68 q68Var = this.b;
        if (q68Var.size() < 0) {
            ul1 ul1Var = this.a;
            q68Var.add(new wo5(ul1Var.f + ul1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{t6cVar}));
        }
    }

    public final void m(t6c t6cVar) {
        q68 q68Var = this.b;
        if (q68Var.size() < 0) {
            ul1 ul1Var = this.a;
            q68Var.add(new wo5(ul1Var.f + ul1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(ul1Var.i()), t6cVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
