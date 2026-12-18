package defpackage;
public final class hz4 {
    public final rkc a;
    public skc d;
    public hh3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public ew4 l;
    public ew4 m;
    public boolean n;
    public final mkc b = new mkc();
    public final jd8 c = new jd8();
    public final jd8 j = new jd8(1);
    public final jd8 k = new jd8();

    public hz4(rkc rkcVar, skc skcVar, hh3 hh3Var, ew4 ew4Var) {
        this.a = rkcVar;
        this.d = skcVar;
        this.e = hh3Var;
        this.m = ew4Var;
        if (oqc.f(ew4Var.t)) {
            this.l = ew4Var;
        }
        this.d = skcVar;
        this.e = hh3Var;
        if (this.l == null) {
            rkcVar.g(this.m);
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

    public final lkc b() {
        if (this.n) {
            mkc mkcVar = this.b;
            hh3 hh3Var = mkcVar.a;
            String str = ovc.a;
            int i = hh3Var.a;
            lkc lkcVar = mkcVar.m;
            if (lkcVar == null) {
                lkc[] lkcVarArr = this.d.a.n;
                if (lkcVarArr == null) {
                    lkcVar = null;
                } else {
                    lkcVar = lkcVarArr[i];
                }
            }
            if (lkcVar != null && lkcVar.a) {
                return lkcVar;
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
        jd8 jd8Var;
        boolean z;
        boolean z2;
        int i3;
        lkc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        mkc mkcVar = this.b;
        if (i4 != 0) {
            jd8Var = mkcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ovc.a;
            int length = bArr.length;
            jd8 jd8Var2 = this.k;
            jd8Var2.L(length, bArr);
            i4 = bArr.length;
            jd8Var = jd8Var2;
        }
        int i5 = this.f;
        if (mkcVar.k && mkcVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        jd8 jd8Var3 = this.j;
        byte[] bArr2 = jd8Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        jd8Var3.N(0);
        rkc rkcVar = this.a;
        rkcVar.b(jd8Var3, 1, 1);
        rkcVar.b(jd8Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        jd8 jd8Var4 = this.c;
        if (!z) {
            jd8Var4.K(8);
            byte[] bArr3 = jd8Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            rkcVar.b(jd8Var4, 8, 1);
            return i4 + 9;
        }
        jd8 jd8Var5 = mkcVar.n;
        int H = jd8Var5.H();
        jd8Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            jd8Var4.K(i6);
            byte[] bArr4 = jd8Var4.a;
            jd8Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            jd8Var4 = jd8Var5;
        }
        rkcVar.b(jd8Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        mkc mkcVar = this.b;
        mkcVar.d = 0;
        mkcVar.p = 0L;
        mkcVar.q = false;
        mkcVar.k = false;
        mkcVar.o = false;
        mkcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
