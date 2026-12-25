package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class pxb implements rf4 {
    public final uxb a;
    public final gx4 b;
    public final ArrayList c;
    public llc f;
    public tf4 g;
    public v16 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = swc.b;
    public final yd8 d = new yd8();

    public pxb(uxb uxbVar, gx4 gx4Var) {
        gx4 gx4Var2;
        this.a = uxbVar;
        if (gx4Var != null) {
            fx4 a = gx4Var.a();
            a.s = lt7.n("application/x-media3-cues");
            a.k = gx4Var.t;
            a.T = uxbVar.t();
            gx4Var2 = new gx4(a);
        } else {
            gx4Var2 = null;
        }
        this.b = gx4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = swc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.sf4 r20, defpackage.u41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pxb.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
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
        tjf.q(z);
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
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        tjf.q(z);
        this.g = tf4Var;
        llc m1 = tf4Var.m1(0, 3);
        this.f = m1;
        gx4 gx4Var = this.b;
        if (gx4Var != null) {
            m1.g(gx4Var);
            tf4Var.Z();
            v16 v16Var = new v16(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = v16Var;
            tf4Var.z1(v16Var);
        }
        this.j = (byte) 1;
    }

    public final void g(oxb oxbVar) {
        this.f.getClass();
        byte[] bArr = oxbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        yd8 yd8Var = this.d;
        yd8Var.L(length2, bArr);
        this.f.e(length, yd8Var);
        this.f.a(oxbVar.a, 1, length, 0, null);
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
    public final rf4 a() {
        return this;
    }
}
