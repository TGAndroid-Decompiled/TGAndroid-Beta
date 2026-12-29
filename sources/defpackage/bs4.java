package defpackage;

import java.util.List;
public final class bs4 implements xb4 {
    public final r88 a = new r88(4);
    public final r88 b = new r88(9);
    public final r88 c = new r88(11);
    public final r88 d = new r88();
    public final m4a e;
    public zb4 f;
    public byte g;
    public boolean h;
    public long i;
    public int j;
    public short k;
    public int l;
    public long m;
    public boolean n;
    public c60 o;
    public bhf p;

    public bs4() {
        ?? a43Var = new a43(new fs3());
        a43Var.b = -9223372036854775807L;
        a43Var.c = new long[0];
        a43Var.d = new long[0];
        this.e = a43Var;
        this.g = (byte) 1;
    }

    @Override
    public final int b(defpackage.yb4 r34, defpackage.p31 r35) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bs4.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
        r88 r88Var = this.a;
        td3 td3Var = (td3) yb4Var;
        td3Var.i(r88Var.a, 0, 3, false);
        r88Var.N(0);
        if (r88Var.D() == 4607062) {
            td3Var.i(r88Var.a, 0, 2, false);
            r88Var.N(0);
            if ((r88Var.H() & 250) == 0) {
                td3Var.i(r88Var.a, 0, 4, false);
                r88Var.N(0);
                int m = r88Var.m();
                td3Var.f = 0;
                td3Var.a(m, false);
                td3Var.i(r88Var.a, 0, 4, false);
                r88Var.N(0);
                if (r88Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final void d(long j, long j2) {
        if (j == 0) {
            this.g = (byte) 1;
            this.h = false;
        } else {
            this.g = (byte) 3;
        }
        this.j = 0;
    }

    @Override
    public final List e() {
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        this.f = zb4Var;
    }

    public final r88 g(td3 td3Var) {
        int i = this.l;
        r88 r88Var = this.d;
        byte[] bArr = r88Var.a;
        if (i > bArr.length) {
            r88Var.L(0, new byte[Math.max(bArr.length << 1, i)]);
        } else {
            r88Var.N(0);
        }
        r88Var.M(this.l);
        td3Var.g(r88Var.a, 0, this.l, false);
        return r88Var;
    }

    @Override
    public final xb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
