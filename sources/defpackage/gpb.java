package defpackage;

import java.io.EOFException;
public final class gpb implements e0f {
    public final e0f a;
    public final dpb b;
    public fpb g;
    public et4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = lbf.b;
    public final r88 c = new r88();

    public gpb(e0f e0fVar, dpb dpbVar) {
        this.a = e0fVar;
        this.b = dpbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.d0f r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gpb.a(long, int, int, int, d0f):void");
    }

    @Override
    public final void b(r88 r88Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(r88Var, i, i2);
            return;
        }
        h(i);
        r88Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(a93 a93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(a93Var, i, z);
        }
        h(i);
        int read = a93Var.read(this.f, this.e, i);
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
    public final void e(int i, r88 r88Var) {
        mob.f(this, r88Var, i);
    }

    @Override
    public final int f(a93 a93Var, int i, boolean z) {
        return c(a93Var, i, z);
    }

    @Override
    public final void g(et4 et4Var) {
        boolean z;
        fpb fpbVar;
        et4Var.t.getClass();
        String str = et4Var.t;
        if (xn7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        wyh.f(z);
        boolean equals = et4Var.equals(this.h);
        dpb dpbVar = this.b;
        if (!equals) {
            this.h = et4Var;
            if (dpbVar.h(et4Var)) {
                fpbVar = dpbVar.m(et4Var);
            } else {
                fpbVar = null;
            }
            this.g = fpbVar;
        }
        fpb fpbVar2 = this.g;
        e0f e0fVar = this.a;
        if (fpbVar2 == null) {
            e0fVar.g(et4Var);
            return;
        }
        dt4 a = et4Var.a();
        a.s = xn7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = dpbVar.x(et4Var);
        mob.u(a, e0fVar);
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
