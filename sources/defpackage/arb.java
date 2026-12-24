package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class arb implements za4 {
    public final frb a;
    public final is4 b;
    public final ArrayList c;
    public wec f;
    public bb4 g;
    public hw5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = spc.b;
    public final m88 d = new m88();

    public arb(frb frbVar, is4 is4Var) {
        is4 is4Var2;
        this.a = frbVar;
        if (is4Var != null) {
            hs4 a = is4Var.a();
            a.s = yn7.n("application/x-media3-cues");
            a.k = is4Var.t;
            a.T = frbVar.o();
            is4Var2 = new is4(a);
        } else {
            is4Var2 = null;
        }
        this.b = is4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = spc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.ab4 r20, defpackage.b31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.arb.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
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
        uaf.p(z);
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
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        uaf.p(z);
        this.g = bb4Var;
        wec r0 = bb4Var.r0(0, 3);
        this.f = r0;
        is4 is4Var = this.b;
        if (is4Var != null) {
            r0.g(is4Var);
            bb4Var.j0();
            hw5 hw5Var = new hw5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = hw5Var;
            bb4Var.u0(hw5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(zqb zqbVar) {
        this.f.getClass();
        byte[] bArr = zqbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        m88 m88Var = this.d;
        m88Var.L(length2, bArr);
        this.f.e(length, m88Var);
        this.f.a(zqbVar.a, 1, length, 0, null);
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
    public final za4 a() {
        return this;
    }
}
