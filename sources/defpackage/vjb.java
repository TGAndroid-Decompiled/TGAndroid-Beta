package defpackage;

import java.io.EOFException;
public final class vjb implements a7c {
    public final a7c a;
    public final sjb b;
    public ujb g;
    public kq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = jhc.b;
    public final m28 c = new m28();

    public vjb(a7c a7cVar, sjb sjbVar) {
        this.a = a7cVar;
        this.b = sjbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.z6c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vjb.a(long, int, int, int, z6c):void");
    }

    @Override
    public final void b(m28 m28Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(m28Var, i, i2);
            return;
        }
        h(i);
        m28Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(f83 f83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(f83Var, i, z);
        }
        h(i);
        int read = f83Var.read(this.f, this.e, i);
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
    public final void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override
    public final void g(kq4 kq4Var) {
        boolean z;
        ujb ujbVar;
        kq4Var.t.getClass();
        String str = kq4Var.t;
        if (pj7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        x1f.f(z);
        boolean equals = kq4Var.equals(this.h);
        sjb sjbVar = this.b;
        if (!equals) {
            this.h = kq4Var;
            if (sjbVar.i(kq4Var)) {
                ujbVar = sjbVar.v(kq4Var);
            } else {
                ujbVar = null;
            }
            this.g = ujbVar;
        }
        ujb ujbVar2 = this.g;
        a7c a7cVar = this.a;
        if (ujbVar2 == null) {
            a7cVar.g(kq4Var);
            return;
        }
        jq4 a = kq4Var.a();
        a.s = pj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = sjbVar.B(kq4Var);
        nsb.w(a, a7cVar);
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
