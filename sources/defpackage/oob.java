package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class oob implements bb4 {
    public final tob a;
    public final hs4 b;
    public final ArrayList c;
    public dcc f;
    public db4 g;
    public uv5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = nmc.b;
    public final s68 d = new s68();

    public oob(tob tobVar, hs4 hs4Var) {
        hs4 hs4Var2;
        this.a = tobVar;
        if (hs4Var != null) {
            gs4 a = hs4Var.a();
            a.s = tm7.n("application/x-media3-cues");
            a.k = hs4Var.t;
            a.T = tobVar.p();
            hs4Var2 = new hs4(a);
        } else {
            hs4Var2 = null;
        }
        this.b = hs4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = nmc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.cb4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oob.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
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
        k7f.p(z);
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
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        k7f.p(z);
        this.g = db4Var;
        dcc m0 = db4Var.m0(0, 3);
        this.f = m0;
        hs4 hs4Var = this.b;
        if (hs4Var != null) {
            m0.g(hs4Var);
            db4Var.C();
            uv5 uv5Var = new uv5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = uv5Var;
            db4Var.w0(uv5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(nob nobVar) {
        this.f.getClass();
        byte[] bArr = nobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        s68 s68Var = this.d;
        s68Var.L(length2, bArr);
        this.f.e(length, s68Var);
        this.f.a(nobVar.a, 1, length, 0, null);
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
    public final bb4 a() {
        return this;
    }
}
