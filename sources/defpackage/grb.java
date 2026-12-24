package defpackage;

import java.io.EOFException;
public final class grb implements wec {
    public final wec a;
    public final drb b;
    public frb g;
    public is4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = spc.b;
    public final m88 c = new m88();

    public grb(wec wecVar, drb drbVar) {
        this.a = wecVar;
        this.b = drbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.vec r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grb.a(long, int, int, int, vec):void");
    }

    @Override
    public final void b(m88 m88Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(m88Var, i, i2);
            return;
        }
        h(i);
        m88Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(p93 p93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(p93Var, i, z);
        }
        h(i);
        int read = p93Var.read(this.f, this.e, i);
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
    public final void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override
    public final void g(is4 is4Var) {
        boolean z;
        frb frbVar;
        is4Var.t.getClass();
        String str = is4Var.t;
        if (yn7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        uaf.f(z);
        boolean equals = is4Var.equals(this.h);
        drb drbVar = this.b;
        if (!equals) {
            this.h = is4Var;
            if (drbVar.g(is4Var)) {
                frbVar = drbVar.n(is4Var);
            } else {
                frbVar = null;
            }
            this.g = frbVar;
        }
        frb frbVar2 = this.g;
        wec wecVar = this.a;
        if (frbVar2 == null) {
            wecVar.g(is4Var);
            return;
        }
        hs4 a = is4Var.a();
        a.s = yn7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = drbVar.y(is4Var);
        m0c.v(a, wecVar);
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
