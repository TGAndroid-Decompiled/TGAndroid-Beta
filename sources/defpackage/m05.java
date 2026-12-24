package defpackage;
public final class m05 {
    public final vmc a;
    public wmc d;
    public li3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ix4 l;
    public ix4 m;
    public boolean n;
    public final qmc b = new qmc();
    public final ye8 c = new ye8();
    public final ye8 j = new ye8(1);
    public final ye8 k = new ye8();

    public m05(vmc vmcVar, wmc wmcVar, li3 li3Var, ix4 ix4Var) {
        this.a = vmcVar;
        this.d = wmcVar;
        this.e = li3Var;
        this.m = ix4Var;
        if (wsc.f(ix4Var.t)) {
            this.l = ix4Var;
        }
        this.d = wmcVar;
        this.e = li3Var;
        if (this.l == null) {
            vmcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i;
        if (!this.n) {
            i = this.d.g[this.f];
        } else if (this.b.j[this.f]) {
            i = 1;
        } else {
            i = 0;
        }
        if (b() != null) {
            return i | 1073741824;
        }
        return i;
    }

    public final pmc b() {
        if (this.n) {
            qmc qmcVar = this.b;
            li3 li3Var = qmcVar.a;
            String str = ayc.a;
            int i = li3Var.a;
            pmc pmcVar = qmcVar.m;
            if (pmcVar == null) {
                pmc[] pmcVarArr = this.d.a.n;
                if (pmcVarArr == null) {
                    pmcVar = null;
                } else {
                    pmcVar = pmcVarArr[i];
                }
            }
            if (pmcVar != null && pmcVar.a) {
                return pmcVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        ye8 ye8Var;
        boolean z;
        boolean z2;
        int i3;
        pmc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        qmc qmcVar = this.b;
        if (i4 != 0) {
            ye8Var = qmcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ayc.a;
            int length = bArr.length;
            ye8 ye8Var2 = this.k;
            ye8Var2.L(length, bArr);
            i4 = bArr.length;
            ye8Var = ye8Var2;
        }
        int i5 = this.f;
        if (qmcVar.k && qmcVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        ye8 ye8Var3 = this.j;
        byte[] bArr2 = ye8Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        ye8Var3.N(0);
        vmc vmcVar = this.a;
        vmcVar.b(ye8Var3, 1, 1);
        vmcVar.b(ye8Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        ye8 ye8Var4 = this.c;
        if (!z) {
            ye8Var4.K(8);
            byte[] bArr3 = ye8Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            vmcVar.b(ye8Var4, 8, 1);
            return i4 + 9;
        }
        ye8 ye8Var5 = qmcVar.n;
        int H = ye8Var5.H();
        ye8Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            ye8Var4.K(i6);
            byte[] bArr4 = ye8Var4.a;
            ye8Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            ye8Var4 = ye8Var5;
        }
        vmcVar.b(ye8Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        qmc qmcVar = this.b;
        qmcVar.d = 0;
        qmcVar.p = 0L;
        qmcVar.q = false;
        qmcVar.k = false;
        qmcVar.o = false;
        qmcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
