package defpackage;

import java.io.EOFException;
public final class kmb implements p9c {
    public final p9c a;
    public final hmb b;
    public jmb g;
    public or4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = dkc.b;
    public final r48 c = new r48();

    public kmb(p9c p9cVar, hmb hmbVar) {
        this.a = p9cVar;
        this.b = hmbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.o9c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kmb.a(long, int, int, int, o9c):void");
    }

    @Override
    public final void b(r48 r48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(r48Var, i, i2);
            return;
        }
        h(i);
        r48Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(d93 d93Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(d93Var, i, z);
        }
        h(i);
        int read = d93Var.read(this.f, this.e, i);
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
    public final void e(int i, r48 r48Var) {
        pvb.b(this, r48Var, i);
    }

    @Override
    public final int f(d93 d93Var, int i, boolean z) {
        return c(d93Var, i, z);
    }

    @Override
    public final void g(or4 or4Var) {
        boolean z;
        jmb jmbVar;
        or4Var.t.getClass();
        String str = or4Var.t;
        if (al7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        u4f.f(z);
        boolean equals = or4Var.equals(this.h);
        hmb hmbVar = this.b;
        if (!equals) {
            this.h = or4Var;
            if (hmbVar.j(or4Var)) {
                jmbVar = hmbVar.v(or4Var);
            } else {
                jmbVar = null;
            }
            this.g = jmbVar;
        }
        jmb jmbVar2 = this.g;
        p9c p9cVar = this.a;
        if (jmbVar2 == null) {
            p9cVar.g(or4Var);
            return;
        }
        nr4 a = or4Var.a();
        a.s = al7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = hmbVar.y(or4Var);
        pvb.v(a, p9cVar);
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
