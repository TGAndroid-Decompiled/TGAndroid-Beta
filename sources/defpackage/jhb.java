package defpackage;

import java.io.EOFException;
public final class jhb implements o4c {
    public final o4c a;
    public final ghb b;
    public ihb g;
    public ip4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = xec.b;
    public final b08 c = new b08();

    public jhb(o4c o4cVar, ghb ghbVar) {
        this.a = o4cVar;
        this.b = ghbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.n4c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jhb.a(long, int, int, int, n4c):void");
    }

    @Override
    public final void b(b08 b08Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(b08Var, i, i2);
            return;
        }
        h(i);
        b08Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(i73 i73Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(i73Var, i, z);
        }
        h(i);
        int read = i73Var.read(this.f, this.e, i);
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
    public final void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override
    public final void g(ip4 ip4Var) {
        boolean z;
        ihb ihbVar;
        ip4Var.t.getClass();
        String str = ip4Var.t;
        if (lh7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        yye.f(z);
        boolean equals = ip4Var.equals(this.h);
        ghb ghbVar = this.b;
        if (!equals) {
            this.h = ip4Var;
            if (ghbVar.j(ip4Var)) {
                ihbVar = ghbVar.s(ip4Var);
            } else {
                ihbVar = null;
            }
            this.g = ihbVar;
        }
        ihb ihbVar2 = this.g;
        o4c o4cVar = this.a;
        if (ihbVar2 == null) {
            o4cVar.g(ip4Var);
            return;
        }
        hp4 a = ip4Var.a();
        a.s = lh7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = ghbVar.y(ip4Var);
        mqb.v(a, o4cVar);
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
