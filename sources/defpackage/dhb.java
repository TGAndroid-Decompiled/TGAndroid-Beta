package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class dhb implements n84 {
    public final ihb a;
    public final ip4 b;
    public final ArrayList c;
    public o4c f;
    public p84 g;
    public kq5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = xec.b;
    public final b08 d = new b08();

    public dhb(ihb ihbVar, ip4 ip4Var) {
        ip4 ip4Var2;
        this.a = ihbVar;
        if (ip4Var != null) {
            hp4 a = ip4Var.a();
            a.s = lh7.n("application/x-media3-cues");
            a.k = ip4Var.t;
            a.T = ihbVar.s();
            ip4Var2 = new ip4(a);
        } else {
            ip4Var2 = null;
        }
        this.b = ip4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = xec.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.o84 r20, defpackage.w11 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhb.b(o84, w11):int");
    }

    @Override
    public final boolean c(o84 o84Var) {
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
        yye.p(z);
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
        mp5 mp5Var = op5.b;
        return rb9.e;
    }

    @Override
    public final void f(p84 p84Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        yye.p(z);
        this.g = p84Var;
        o4c e0 = p84Var.e0(0, 3);
        this.f = e0;
        ip4 ip4Var = this.b;
        if (ip4Var != null) {
            e0.g(ip4Var);
            p84Var.D();
            kq5 kq5Var = new kq5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = kq5Var;
            p84Var.m0(kq5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(chb chbVar) {
        this.f.getClass();
        byte[] bArr = chbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        b08 b08Var = this.d;
        b08Var.L(length2, bArr);
        this.f.e(length, b08Var);
        this.f.a(chbVar.a, 1, length, 0, null);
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
    public final n84 a() {
        return this;
    }
}
