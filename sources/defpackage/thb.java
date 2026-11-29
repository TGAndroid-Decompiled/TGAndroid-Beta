package defpackage;

import java.io.EOFException;
public final class thb implements y4c {
    public final y4c a;
    public final qhb b;
    public shb g;
    public np4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ifc.b;
    public final n08 c = new n08();

    public thb(y4c y4cVar, qhb qhbVar) {
        this.a = y4cVar;
        this.b = qhbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.x4c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.thb.a(long, int, int, int, x4c):void");
    }

    @Override
    public final void b(n08 n08Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(n08Var, i, i2);
            return;
        }
        h(i);
        n08Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(h83 h83Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(h83Var, i, z);
        }
        h(i);
        int read = h83Var.read(this.f, this.e, i);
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
    public final void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        boolean z;
        shb shbVar;
        np4Var.t.getClass();
        String str = np4Var.t;
        if (hi7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        kze.f(z);
        boolean equals = np4Var.equals(this.h);
        qhb qhbVar = this.b;
        if (!equals) {
            this.h = np4Var;
            if (qhbVar.j(np4Var)) {
                shbVar = qhbVar.r(np4Var);
            } else {
                shbVar = null;
            }
            this.g = shbVar;
        }
        shb shbVar2 = this.g;
        y4c y4cVar = this.a;
        if (shbVar2 == null) {
            y4cVar.g(np4Var);
            return;
        }
        mp4 a = np4Var.a();
        a.s = hi7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = qhbVar.y(np4Var);
        yqb.v(a, y4cVar);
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
