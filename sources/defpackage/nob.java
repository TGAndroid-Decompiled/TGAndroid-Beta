package defpackage;

import java.io.EOFException;
public final class nob implements wbc {
    public final wbc a;
    public final kob b;
    public mob g;
    public fs4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = gmc.b;
    public final p68 c = new p68();

    public nob(wbc wbcVar, kob kobVar) {
        this.a = wbcVar;
        this.b = kobVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.vbc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nob.a(long, int, int, int, vbc):void");
    }

    @Override
    public final void b(p68 p68Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(p68Var, i, i2);
            return;
        }
        h(i);
        p68Var.k(this.e, i, this.f);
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
    public final void e(int i, p68 p68Var) {
        c4c.b(this, p68Var, i);
    }

    @Override
    public final int f(u93 u93Var, int i, boolean z) {
        return c(u93Var, i, z);
    }

    @Override
    public final void g(fs4 fs4Var) {
        boolean z;
        mob mobVar;
        fs4Var.t.getClass();
        String str = fs4Var.t;
        if (qm7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        a7f.f(z);
        boolean equals = fs4Var.equals(this.h);
        kob kobVar = this.b;
        if (!equals) {
            this.h = fs4Var;
            if (kobVar.g(fs4Var)) {
                mobVar = kobVar.p(fs4Var);
            } else {
                mobVar = null;
            }
            this.g = mobVar;
        }
        mob mobVar2 = this.g;
        wbc wbcVar = this.a;
        if (mobVar2 == null) {
            wbcVar.g(fs4Var);
            return;
        }
        es4 a = fs4Var.a();
        a.s = qm7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = kobVar.y(fs4Var);
        c4c.v(a, wbcVar);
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
