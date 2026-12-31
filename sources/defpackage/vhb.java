package defpackage;

import java.io.EOFException;
public final class vhb implements m8f {
    public final m8f a;
    public final shb b;
    public uhb g;
    public qq4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = pjf.b;
    public final h48 c = new h48();

    public vhb(m8f m8fVar, shb shbVar) {
        this.a = m8fVar;
        this.b = shbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.l8f r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vhb.a(long, int, int, int, l8f):void");
    }

    @Override
    public final void b(h48 h48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(h48Var, i, i2);
            return;
        }
        h(i);
        h48Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(l73 l73Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(l73Var, i, z);
        }
        h(i);
        int read = l73Var.read(this.f, this.e, i);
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
    public final void e(int i, h48 h48Var) {
        loa.f(this, h48Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(qq4 qq4Var) {
        boolean z;
        uhb uhbVar;
        qq4Var.t.getClass();
        String str = qq4Var.t;
        if (rj7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        a7i.f(z);
        boolean equals = qq4Var.equals(this.h);
        shb shbVar = this.b;
        if (!equals) {
            this.h = qq4Var;
            if (shbVar.l(qq4Var)) {
                uhbVar = shbVar.v(qq4Var);
            } else {
                uhbVar = null;
            }
            this.g = uhbVar;
        }
        uhb uhbVar2 = this.g;
        m8f m8fVar = this.a;
        if (uhbVar2 == null) {
            m8fVar.g(qq4Var);
            return;
        }
        pq4 a = qq4Var.a();
        a.s = rj7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = shbVar.C(qq4Var);
        loa.t(a, m8fVar);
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
