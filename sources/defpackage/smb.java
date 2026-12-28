package defpackage;

import java.util.ArrayList;
import java.util.List;
public final class smb implements wb4 {
    public final xmb a;
    public final dt4 b;
    public final ArrayList c;
    public axe f;
    public yb4 g;
    public bw5 h;
    public int i;
    public byte j;
    public long[] k;
    public long l;
    public byte[] e = t7f.b;
    public final z68 d = new z68();

    public smb(xmb xmbVar, dt4 dt4Var) {
        dt4 dt4Var2;
        this.a = xmbVar;
        if (dt4Var != null) {
            ct4 a = dt4Var.a();
            a.s = sm7.n("application/x-media3-cues");
            a.k = dt4Var.t;
            a.T = xmbVar.r0();
            dt4Var2 = new dt4(a);
        } else {
            dt4Var2 = null;
        }
        this.b = dt4Var2;
        this.c = new ArrayList();
        this.j = (byte) 0;
        this.k = t7f.c;
        this.l = -9223372036854775807L;
    }

    @Override
    public final int b(defpackage.xb4 r20, defpackage.o31 r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smb.b(xb4, o31):int");
    }

    @Override
    public final boolean c(xb4 xb4Var) {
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
        evh.q(z);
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
        xr4 xr4Var = dv5.b;
        return oh9.e;
    }

    @Override
    public final void f(yb4 yb4Var) {
        boolean z;
        if (this.j == 0) {
            z = true;
        } else {
            z = false;
        }
        evh.q(z);
        this.g = yb4Var;
        axe X0 = yb4Var.X0(0, 3);
        this.f = X0;
        dt4 dt4Var = this.b;
        if (dt4Var != null) {
            X0.g(dt4Var);
            yb4Var.n0();
            bw5 bw5Var = new bw5(-9223372036854775807L, new long[]{0}, new long[]{0});
            this.h = bw5Var;
            yb4Var.Z0(bw5Var);
        }
        this.j = (byte) 1;
    }

    public final void g(rmb rmbVar) {
        this.f.getClass();
        byte[] bArr = rmbVar.b;
        int length = bArr.length;
        int length2 = bArr.length;
        z68 z68Var = this.d;
        z68Var.L(length2, bArr);
        this.f.e(length, z68Var);
        this.f.a(rmbVar.a, 1, length, 0, null);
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
    public final wb4 a() {
        return this;
    }
}
