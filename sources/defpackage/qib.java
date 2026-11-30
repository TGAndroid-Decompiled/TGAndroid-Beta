package defpackage;

import java.io.EOFException;
public final class qib implements v5c {
    public final v5c a;
    public final nib b;
    public pib g;
    public np4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = egc.b;
    public final i18 c = new i18();

    public qib(v5c v5cVar, nib nibVar) {
        this.a = v5cVar;
        this.b = nibVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.u5c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qib.a(long, int, int, int, u5c):void");
    }

    @Override
    public final void b(i18 i18Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(i18Var, i, i2);
            return;
        }
        h(i);
        i18Var.k(this.e, i, this.f);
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
    public final void e(int i, i18 i18Var) {
        irb.b(this, i18Var, i);
    }

    @Override
    public final int f(l73 l73Var, int i, boolean z) {
        return c(l73Var, i, z);
    }

    @Override
    public final void g(np4 np4Var) {
        boolean z;
        pib pibVar;
        np4Var.t.getClass();
        String str = np4Var.t;
        if (oi7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        u0f.f(z);
        boolean equals = np4Var.equals(this.h);
        nib nibVar = this.b;
        if (!equals) {
            this.h = np4Var;
            if (nibVar.j(np4Var)) {
                pibVar = nibVar.r(np4Var);
            } else {
                pibVar = null;
            }
            this.g = pibVar;
        }
        pib pibVar2 = this.g;
        v5c v5cVar = this.a;
        if (pibVar2 == null) {
            v5cVar.g(np4Var);
            return;
        }
        mp4 a = np4Var.a();
        a.s = oi7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = nibVar.B(np4Var);
        irb.w(a, v5cVar);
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
