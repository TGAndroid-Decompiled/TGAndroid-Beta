package defpackage;

import java.io.EOFException;
public final class bzb implements vmc {
    public final vmc a;
    public final yyb b;
    public azb g;
    public ix4 h;
    public boolean i;
    public int d = 0;
    public int e = 0;
    public byte[] f = ayc.b;
    public final ye8 c = new ye8();

    public bzb(vmc vmcVar, yyb yybVar) {
        this.a = vmcVar;
        this.b = yybVar;
    }

    @Override
    public final void a(long r6, int r8, int r9, int r10, defpackage.umc r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bzb.a(long, int, int, int, umc):void");
    }

    @Override
    public final void b(ye8 ye8Var, int i, int i2) {
        if (this.g == null) {
            this.a.b(ye8Var, i, i2);
            return;
        }
        h(i);
        ye8Var.k(this.e, i, this.f);
        this.e += i;
    }

    @Override
    public final int c(ec3 ec3Var, int i, boolean z) {
        if (this.g == null) {
            return this.a.c(ec3Var, i, z);
        }
        h(i);
        int read = ec3Var.read(this.f, this.e, i);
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
    public final void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override
    public final void g(ix4 ix4Var) {
        boolean z;
        azb azbVar;
        ix4Var.t.getClass();
        String str = ix4Var.t;
        if (zt7.h(str) == 3) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        boolean equals = ix4Var.equals(this.h);
        yyb yybVar = this.b;
        if (!equals) {
            this.h = ix4Var;
            if (yybVar.t(ix4Var)) {
                azbVar = yybVar.M(ix4Var);
            } else {
                azbVar = null;
            }
            this.g = azbVar;
        }
        azb azbVar2 = this.g;
        vmc vmcVar = this.a;
        if (azbVar2 == null) {
            vmcVar.g(ix4Var);
            return;
        }
        hx4 a = ix4Var.a();
        a.s = zt7.n("application/x-media3-cues");
        a.k = str;
        a.x = Long.MAX_VALUE;
        a.T = yybVar.W0(ix4Var);
        xyb.t(a, vmcVar);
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
