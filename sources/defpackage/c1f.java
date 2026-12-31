package defpackage;

import java.util.Arrays;
public final class c1f {
    public static final char[] r;
    public static final int[] s = {8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, 144, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
    public final fl1 a;
    public final i48 b;
    public zx5 d;
    public x0f i;
    public final w0f j;
    public final v0f k;
    public final r0f l;
    public final t0f m;
    public final s0f n;
    public String o;
    public final int[] p;
    public final int[] q;
    public s3f c = s3f.a;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);

    static {
        char[] cArr = {'\t', '\n', '\r', '\f', ' ', '<', '&'};
        r = cArr;
        Arrays.sort(cArr);
    }

    public c1f(fl1 fl1Var, i48 i48Var) {
        ?? x0fVar = new x0f(2);
        x0fVar.m = new b00();
        this.j = x0fVar;
        this.k = new x0f(3);
        this.l = new zx5(5, (byte) 2);
        this.m = new t0f();
        this.n = new s0f();
        this.p = new int[1];
        this.q = new int[2];
        this.a = fl1Var;
        this.b = i48Var;
    }

    public final void a(s3f s3fVar) {
        this.a.a();
        this.c = s3fVar;
    }

    public final void b(String str) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Invalid character reference: %s", new Object[]{str}));
        }
    }

    public final int[] c(java.lang.Character r18, boolean r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c1f.c(java.lang.Character, boolean):int[]");
    }

    public final x0f d(boolean z) {
        x0f x0fVar;
        if (z) {
            x0fVar = this.j;
            x0fVar.B();
        } else {
            x0fVar = this.k;
            x0fVar.s();
        }
        this.i = x0fVar;
        return x0fVar;
    }

    public final void e() {
        zx5.t(this.h);
    }

    public final void f(char c) {
        h(String.valueOf(c));
    }

    public final void g(zx5 zx5Var) {
        if (!this.e) {
            this.d = zx5Var;
            this.e = true;
            int i = zx5Var.b;
            if (i == 2) {
                this.o = ((w0f) zx5Var).e;
                return;
            } else if (i == 3 && ((v0f) zx5Var).m != null) {
                i48 i48Var = this.b;
                if (i48Var.size() < 0) {
                    fl1 fl1Var = this.a;
                    am5 am5Var = new am5();
                    am5Var.b = fl1Var.f + fl1Var.e;
                    am5Var.c = "Attributes incorrectly present on end tag";
                    i48Var.add(am5Var);
                    return;
                }
                return;
            } else {
                return;
            }
        }
        qf6.j("There is an unread token pending!");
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
        x0f x0fVar = this.i;
        if (x0fVar.g != null) {
            x0fVar.A();
        }
        g(this.i);
    }

    public final void l(s3f s3fVar) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{s3fVar}));
        }
    }

    public final void m(s3f s3fVar) {
        i48 i48Var = this.b;
        if (i48Var.size() < 0) {
            fl1 fl1Var = this.a;
            i48Var.add(new am5(fl1Var.f + fl1Var.e, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(fl1Var.i()), s3fVar}));
        }
    }

    public final boolean n() {
        if (this.o != null && this.i.z().equalsIgnoreCase(this.o)) {
            return true;
        }
        return false;
    }
}
