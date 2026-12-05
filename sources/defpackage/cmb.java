package defpackage;

import java.io.EOFException;
public final class cmb implements j9c {
    public final j9c a;
    public final zlb b;
    public bmb g;
    public mr4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = wjc.b;
    public final l48 c = new l48();

    public cmb(j9c j9cVar, zlb zlbVar) {
        this.a = j9cVar;
        this.b = zlbVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.i9c r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cmb.a(long, int, int, int, i9c):void");
    }

    @Override
    public final void b(l48 l48Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(l48Var, i, i2);
            return;
        }
        h(i);
        l48Var.k(this.e, i, this.f);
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
    public final void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override
    public final void g(mr4 mr4Var) {
        boolean z;
        bmb bmbVar;
        mr4Var.t.getClass();
        String str = mr4Var.t;
        if (uk7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        q4f.f(z);
        boolean equals = mr4Var.equals(this.h);
        zlb zlbVar = this.b;
        if (!equals) {
            this.h = mr4Var;
            if (zlbVar.i(mr4Var)) {
                bmbVar = zlbVar.w(mr4Var);
            } else {
                bmbVar = null;
            }
            this.g = bmbVar;
        }
        bmb bmbVar2 = this.g;
        j9c j9cVar = this.a;
        if (bmbVar2 == null) {
            j9cVar.g(mr4Var);
            return;
        }
        lr4 a = mr4Var.a();
        a.s = uk7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = zlbVar.I(mr4Var);
        wub.w(a, j9cVar);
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
