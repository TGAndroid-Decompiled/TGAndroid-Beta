package defpackage;

import java.io.EOFException;
public final class gnb implements jac {
    public final jac a;
    public final dnb b;
    public fnb g;
    public ur4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = wkc.b;
    public final z58 c = new z58();

    public gnb(jac jacVar, dnb dnbVar) {
        this.a = jacVar;
        this.b = dnbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.iac r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gnb.a(long, int, int, int, iac):void");
    }

    @Override
    public final void b(z58 z58Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(z58Var, i, i2);
            return;
        }
        h(i);
        z58Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(i93 i93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(i93Var, i, z);
        }
        h(i);
        int read = i93Var.read(this.f, this.e, i);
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
    public final void e(int i, z58 z58Var) {
        kwb.b(this, z58Var, i);
    }

    @Override
    public final int f(i93 i93Var, int i, boolean z) {
        return c(i93Var, i, z);
    }

    @Override
    public final void g(ur4 ur4Var) {
        boolean z;
        fnb fnbVar;
        ur4Var.t.getClass();
        String str = ur4Var.t;
        if (gm7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        p5f.f(z);
        boolean equals = ur4Var.equals(this.h);
        dnb dnbVar = this.b;
        if (!equals) {
            this.h = ur4Var;
            if (dnbVar.j(ur4Var)) {
                fnbVar = dnbVar.v(ur4Var);
            } else {
                fnbVar = null;
            }
            this.g = fnbVar;
        }
        fnb fnbVar2 = this.g;
        jac jacVar = this.a;
        if (fnbVar2 == null) {
            jacVar.g(ur4Var);
            return;
        }
        tr4 a = ur4Var.a();
        a.s = gm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = dnbVar.A(ur4Var);
        kwb.v(a, jacVar);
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
