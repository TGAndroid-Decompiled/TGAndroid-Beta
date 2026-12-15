package defpackage;
public final class ev4 {
    public final dcc a;
    public ecc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public hs4 l;
    public hs4 m;
    public boolean n;
    public final ybc b = new ybc();
    public final s68 c = new s68();
    public final s68 j = new s68(1);
    public final s68 k = new s68();

    public ev4(dcc dccVar, ecc eccVar, lf3 lf3Var, hs4 hs4Var) {
        this.a = dccVar;
        this.d = eccVar;
        this.e = lf3Var;
        this.m = hs4Var;
        if (red.e(hs4Var.t)) {
            this.l = hs4Var;
        }
        this.d = eccVar;
        this.e = lf3Var;
        if (this.l == null) {
            dccVar.g(this.m);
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

    public final xbc b() {
        if (this.n) {
            ybc ybcVar = this.b;
            lf3 lf3Var = ybcVar.a;
            String str = nmc.a;
            int i = lf3Var.a;
            xbc xbcVar = ybcVar.m;
            if (xbcVar == null) {
                xbc[] xbcVarArr = this.d.a.n;
                if (xbcVarArr == null) {
                    xbcVar = null;
                } else {
                    xbcVar = xbcVarArr[i];
                }
            }
            if (xbcVar != null && xbcVar.a) {
                return xbcVar;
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
        s68 s68Var;
        boolean z;
        boolean z2;
        int i3;
        xbc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        ybc ybcVar = this.b;
        if (i4 != 0) {
            s68Var = ybcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = nmc.a;
            int length = bArr.length;
            s68 s68Var2 = this.k;
            s68Var2.L(length, bArr);
            i4 = bArr.length;
            s68Var = s68Var2;
        }
        int i5 = this.f;
        if (ybcVar.k && ybcVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        s68 s68Var3 = this.j;
        byte[] bArr2 = s68Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        s68Var3.N(0);
        dcc dccVar = this.a;
        dccVar.b(s68Var3, 1, 1);
        dccVar.b(s68Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        s68 s68Var4 = this.c;
        if (!z) {
            s68Var4.K(8);
            byte[] bArr3 = s68Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            dccVar.b(s68Var4, 8, 1);
            return i4 + 9;
        }
        s68 s68Var5 = ybcVar.n;
        int H = s68Var5.H();
        s68Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            s68Var4.K(i6);
            byte[] bArr4 = s68Var4.a;
            s68Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            s68Var4 = s68Var5;
        }
        dccVar.b(s68Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        ybc ybcVar = this.b;
        ybcVar.d = 0;
        ybcVar.p = 0L;
        ybcVar.q = false;
        ybcVar.k = false;
        ybcVar.o = false;
        ybcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
