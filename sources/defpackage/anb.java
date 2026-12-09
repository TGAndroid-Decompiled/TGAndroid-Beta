package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class anb implements ma4 {
    public final fnb a;
    public final ur4 b;
    public final ArrayList c;
    public jac f;
    public oa4 g;
    public yu5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = wkc.b;
    public final z58 d = new z58();

    public anb(fnb fnbVar, ur4 ur4Var) {
        ur4 ur4Var2;
        this.a = fnbVar;
        if (ur4Var != null) {
            tr4 a = ur4Var.a();
            a.s = gm7.n("application/x-media3-cues");
            a.k = ur4Var.t;
            a.T = fnbVar.r();
            ur4Var2 = new ur4(a);
        } else {
            ur4Var2 = null;
        }
        this.b = ur4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = wkc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.na4 r20, defpackage.e31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.anb.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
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
        p5f.p(z);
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
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        p5f.p(z);
        this.g = oa4Var;
        jac m0 = oa4Var.m0(0, 3);
        this.f = m0;
        ur4 ur4Var = this.b;
        if (ur4Var != null) {
            m0.g(ur4Var);
            oa4Var.A();
            yu5 yu5Var = new yu5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = yu5Var;
            oa4Var.x0(yu5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(zmb zmbVar) {
        this.f.getClass();
        byte[] bArr = zmbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        z58 z58Var = this.d;
        z58Var.L(length2, bArr);
        this.f.e(length, z58Var);
        this.f.a(zmbVar.a, 1, length, 0, null);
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
    public final ma4 a() {
        return this;
    }
}
