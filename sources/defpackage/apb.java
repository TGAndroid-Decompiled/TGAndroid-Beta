package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class apb implements xb4 {
    public final fpb a;
    public final et4 b;
    public final ArrayList c;
    public e0f f;
    public zb4 g;
    public dw5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = lbf.b;
    public final r88 d = new r88();

    public apb(fpb fpbVar, et4 et4Var) {
        et4 et4Var2;
        this.a = fpbVar;
        if (et4Var != null) {
            dt4 a = et4Var.a();
            a.s = xn7.n("application/x-media3-cues");
            a.k = et4Var.t;
            a.T = fpbVar.m0();
            et4Var2 = new et4(a);
        } else {
            et4Var2 = null;
        }
        this.b = et4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = lbf.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.yb4 r20, defpackage.p31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.apb.b(yb4, p31):int");
    }

    @Override
    public final boolean c(yb4 yb4Var) {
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
        wyh.q(z);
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
        yr4 yr4Var = fv5.b;
        return gj9.e;
    }

    @Override
    public final void f(zb4 zb4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        wyh.q(z);
        this.g = zb4Var;
        e0f Z0 = zb4Var.Z0(0, 3);
        this.f = Z0;
        et4 et4Var = this.b;
        if (et4Var != null) {
            Z0.g(et4Var);
            zb4Var.z0();
            dw5 dw5Var = new dw5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = dw5Var;
            zb4Var.h1(dw5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(zob zobVar) {
        this.f.getClass();
        byte[] bArr = zobVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        r88 r88Var = this.d;
        r88Var.L(length2, bArr);
        this.f.e(length, r88Var);
        this.f.a(zobVar.a, 1, length, 0, null);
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
    public final xb4 a() {
        return this;
    }
}
