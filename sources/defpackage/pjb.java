package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class pjb implements l94 {
    public final ujb a;
    public final kq4 b;
    public final ArrayList c;
    public a7c f;
    public n94 g;
    public ls5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = jhc.b;
    public final m28 d = new m28();

    public pjb(ujb ujbVar, kq4 kq4Var) {
        kq4 kq4Var2;
        this.a = ujbVar;
        if (kq4Var != null) {
            jq4 a = kq4Var.a();
            a.s = pj7.n("application/x-media3-cues");
            a.k = kq4Var.t;
            a.T = ujbVar.L();
            kq4Var2 = new kq4(a);
        } else {
            kq4Var2 = null;
        }
        this.b = kq4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = jhc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.m94 r20, defpackage.h21 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pjb.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        boolean z;
        byte b = this.j;
        byte b2 = 1;
        if (b != 0 && b != 5) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        this.l = j2;
        byte b3 = this.j;
        if (b3 == 2) {
            this.j = (byte) 1;
        } else {
            b2 = b3;
        }
        if (b2 == 4) {
            this.j = (byte) 3;
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        x1f.p(z);
        this.g = n94Var;
        a7c c0 = n94Var.c0(0, 3);
        this.f = c0;
        kq4 kq4Var = this.b;
        if (kq4Var != null) {
            c0.g(kq4Var);
            n94Var.B();
            ls5 ls5Var = new ls5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = ls5Var;
            n94Var.f0(ls5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(ojb ojbVar) {
        this.f.getClass();
        byte[] bArr = ojbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        m28 m28Var = this.d;
        m28Var.L(length2, bArr);
        this.f.e(length, m28Var);
        this.f.a(ojbVar.a, 1, length, 0, null);
    }

    @Override
    public final void release() {
        if (this.j == 5) {
            return;
        }
        this.a.reset();
        this.j = (byte) 5;
    }

    @Override
    public final l94 a() {
        return this;
    }
}
