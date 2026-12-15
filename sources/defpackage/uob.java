package defpackage;

import java.io.EOFException;
public final class uob implements dcc {
    public final dcc a;
    public final rob b;
    public tob g;
    public hs4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = nmc.b;
    public final s68 c = new s68();

    public uob(dcc dccVar, rob robVar) {
        this.a = dccVar;
        this.b = robVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.ccc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uob.a(long, int, int, int, ccc):void");
    }

    @Override
    public final void b(s68 s68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(s68Var, i, i2);
            return;
        }
        h(i);
        s68Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(u93 u93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(u93Var, i, z);
        }
        h(i);
        int read = u93Var.read(this.f, this.e, i);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        this.e += read;
        return read;
    }

    @Override
    public final void e(int i, s68 s68Var) {
        j4c.b(this, s68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(hs4 hs4Var) {
        boolean z;
        tob tobVar;
        hs4Var.t.getClass();
        String str = hs4Var.t;
        if (tm7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        k7f.f(z);
        boolean equals = hs4Var.equals(this.h);
        rob robVar = this.b;
        if (!equals) {
            this.h = hs4Var;
            if (robVar.g(hs4Var)) {
                tobVar = robVar.p(hs4Var);
            } else {
                tobVar = null;
            }
            this.g = tobVar;
        }
        tob tobVar2 = this.g;
        dcc dccVar = this.a;
        if (tobVar2 == null) {
            dccVar.g(hs4Var);
            return;
        }
        gs4 a = hs4Var.a();
        a.s = tm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = robVar.y(hs4Var);
        j4c.v(a, dccVar);
    }

    public final void h(int i) {
        byte[] bArr;
        int length = this.f.length;
        int i2 = this.e;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.d;
        int max = Math.max(i3 << 1, i + i3);
        byte[] bArr2 = this.f;
        if (max <= bArr2.length) {
            bArr = bArr2;
        } else {
            bArr = new byte[max];
        }
        System.arraycopy(bArr2, this.d, bArr, 0, i3);
        this.d = 0;
        this.e = i3;
        this.f = bArr;
    }

    @Override
    public final void d(long j) {
    }
}
