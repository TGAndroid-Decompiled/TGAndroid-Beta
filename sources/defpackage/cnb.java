package defpackage;

import java.io.EOFException;
public final class cnb implements dac {
    public final dac a;
    public final zmb b;
    public bnb g;
    public sr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = nkc.b;
    public final o58 c = new o58();

    public cnb(dac dacVar, zmb zmbVar) {
        this.a = dacVar;
        this.b = zmbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.cac r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cnb.a(long, int, int, int, cac):void");
    }

    @Override
    public final void b(o58 o58Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(o58Var, i, i2);
            return;
        }
        h(i);
        o58Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(g93 g93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(g93Var, i, z);
        }
        h(i);
        int read = g93Var.read(this.f, this.e, i);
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
    public final void e(int i, o58 o58Var) {
        gwb.b(this, o58Var, i);
    }

    @Override
    public final int f(g93 g93Var, int i, boolean z) {
        return c(g93Var, i, z);
    }

    @Override
    public final void g(sr4 sr4Var) {
        boolean z;
        bnb bnbVar;
        sr4Var.t.getClass();
        String str = sr4Var.t;
        if (tl7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        g5f.f(z);
        boolean equals = sr4Var.equals(this.h);
        zmb zmbVar = this.b;
        if (!equals) {
            this.h = sr4Var;
            if (zmbVar.j(sr4Var)) {
                bnbVar = zmbVar.v(sr4Var);
            } else {
                bnbVar = null;
            }
            this.g = bnbVar;
        }
        bnb bnbVar2 = this.g;
        dac dacVar = this.a;
        if (bnbVar2 == null) {
            dacVar.g(sr4Var);
            return;
        }
        rr4 a = sr4Var.a();
        a.s = tl7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = zmbVar.A(sr4Var);
        gwb.v(a, dacVar);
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
