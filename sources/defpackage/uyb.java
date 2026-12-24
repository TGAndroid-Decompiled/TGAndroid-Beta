package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class uyb implements tf4 {
    public final azb a;
    public final ix4 b;
    public final ArrayList c;
    public vmc f;
    public vf4 g;
    public z16 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = ayc.b;
    public final ye8 d = new ye8();

    public uyb(azb azbVar, ix4 ix4Var) {
        ix4 ix4Var2;
        this.a = azbVar;
        if (ix4Var != null) {
            hx4 a = ix4Var.a();
            a.s = zt7.n("application/x-media3-cues");
            a.k = ix4Var.t;
            a.T = azbVar.t();
            ix4Var2 = new ix4(a);
        } else {
            ix4Var2 = null;
        }
        this.b = ix4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = ayc.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.uf4 r20, defpackage.w41 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uyb.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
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
        alf.q(z);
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
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        alf.q(z);
        this.g = vf4Var;
        vmc n1 = vf4Var.n1(0, 3);
        this.f = n1;
        ix4 ix4Var = this.b;
        if (ix4Var != null) {
            n1.g(ix4Var);
            vf4Var.a0();
            z16 z16Var = new z16(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = z16Var;
            vf4Var.A1(z16Var);
        }
        this.j = (byte) 1;
    }

    public final void g(tyb tybVar) {
        this.f.getClass();
        byte[] bArr = tybVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        ye8 ye8Var = this.d;
        ye8Var.L(length2, bArr);
        this.f.e(length, ye8Var);
        this.f.a(tybVar.a, 1, length, 0, null);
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
    public final tf4 a() {
        return this;
    }
}
