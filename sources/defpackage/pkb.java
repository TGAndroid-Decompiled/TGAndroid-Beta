package defpackage;

import java.io.EOFException;
public final class pkb implements v7c {
    public final v7c a;
    public final mkb b;
    public okb g;
    public er4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = hic.b;
    public final d38 c = new d38();

    public pkb(v7c v7cVar, mkb mkbVar) {
        this.a = v7cVar;
        this.b = mkbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.u7c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pkb.a(long, int, int, int, u7c):void");
    }

    @Override
    public final void b(d38 d38Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(d38Var, i, i2);
            return;
        }
        h(i);
        d38Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(z83 z83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(z83Var, i, z);
        }
        h(i);
        int read = z83Var.read(this.f, this.e, i);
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
    public final void e(int i, d38 d38Var) {
        zzb.b(this, d38Var, i);
    }

    @Override
    public final int f(z83 z83Var, int i, boolean z) {
        return c(z83Var, i, z);
    }

    @Override
    public final void g(er4 er4Var) {
        boolean z;
        okb okbVar;
        er4Var.t.getClass();
        String str = er4Var.t;
        if (jk7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        boolean equals = er4Var.equals(this.h);
        mkb mkbVar = this.b;
        if (!equals) {
            this.h = er4Var;
            if (mkbVar.k(er4Var)) {
                okbVar = mkbVar.w(er4Var);
            } else {
                okbVar = null;
            }
            this.g = okbVar;
        }
        okb okbVar2 = this.g;
        v7c v7cVar = this.a;
        if (okbVar2 == null) {
            v7cVar.g(er4Var);
            return;
        }
        dr4 a = er4Var.a();
        a.s = jk7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = mkbVar.B(er4Var);
        zzb.v(a, v7cVar);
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
