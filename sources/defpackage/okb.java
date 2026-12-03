package defpackage;

import java.io.EOFException;
public final class okb implements u7c {
    public final u7c a;
    public final lkb b;
    public nkb g;
    public cr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = gic.b;
    public final c38 c = new c38();

    public okb(u7c u7cVar, lkb lkbVar) {
        this.a = u7cVar;
        this.b = lkbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.t7c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.okb.a(long, int, int, int, t7c):void");
    }

    @Override
    public final void b(c38 c38Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(c38Var, i, i2);
            return;
        }
        h(i);
        c38Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(y83 y83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(y83Var, i, z);
        }
        h(i);
        int read = y83Var.read(this.f, this.e, i);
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
    public final void e(int i, c38 c38Var) {
        ttb.b(this, c38Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(cr4 cr4Var) {
        boolean z;
        nkb nkbVar;
        cr4Var.t.getClass();
        String str = cr4Var.t;
        if (ik7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        boolean equals = cr4Var.equals(this.h);
        lkb lkbVar = this.b;
        if (!equals) {
            this.h = cr4Var;
            if (lkbVar.k(cr4Var)) {
                nkbVar = lkbVar.w(cr4Var);
            } else {
                nkbVar = null;
            }
            this.g = nkbVar;
        }
        nkb nkbVar2 = this.g;
        u7c u7cVar = this.a;
        if (nkbVar2 == null) {
            u7cVar.g(cr4Var);
            return;
        }
        br4 a = cr4Var.a();
        a.s = ik7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = lkbVar.B(cr4Var);
        ttb.v(a, u7cVar);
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
