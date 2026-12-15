package defpackage;
public final class hv4 {
    public final hcc a;
    public icc d;
    public lf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final ccc b = new ccc();
    public final v68 c = new v68();
    public final v68 j = new v68(1);
    public final v68 k = new v68();

    public hv4(hcc hccVar, icc iccVar, lf3 lf3Var, is4 is4Var) {
        this.a = hccVar;
        this.d = iccVar;
        this.e = lf3Var;
        this.m = is4Var;
        if (ved.e(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = iccVar;
        this.e = lf3Var;
        if (this.l == null) {
            hccVar.g(this.m);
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

    public final bcc b() {
        if (this.n) {
            ccc cccVar = this.b;
            lf3 lf3Var = cccVar.a;
            String str = smc.a;
            int i = lf3Var.a;
            bcc bccVar = cccVar.m;
            if (bccVar == null) {
                bcc[] bccVarArr = this.d.a.n;
                if (bccVarArr == null) {
                    bccVar = null;
                } else {
                    bccVar = bccVarArr[i];
                }
            }
            if (bccVar != null && bccVar.a) {
                return bccVar;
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
        v68 v68Var;
        boolean z;
        boolean z2;
        int i3;
        bcc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        ccc cccVar = this.b;
        if (i4 != 0) {
            v68Var = cccVar.n;
        } else {
            byte[] bArr = b.e;
            String str = smc.a;
            int length = bArr.length;
            v68 v68Var2 = this.k;
            v68Var2.L(length, bArr);
            i4 = bArr.length;
            v68Var = v68Var2;
        }
        int i5 = this.f;
        if (cccVar.k && cccVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        v68 v68Var3 = this.j;
        byte[] bArr2 = v68Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        v68Var3.N(0);
        hcc hccVar = this.a;
        hccVar.b(v68Var3, 1, 1);
        hccVar.b(v68Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        v68 v68Var4 = this.c;
        if (!z) {
            v68Var4.K(8);
            byte[] bArr3 = v68Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            hccVar.b(v68Var4, 8, 1);
            return i4 + 9;
        }
        v68 v68Var5 = cccVar.n;
        int H = v68Var5.H();
        v68Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            v68Var4.K(i6);
            byte[] bArr4 = v68Var4.a;
            v68Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            v68Var4 = v68Var5;
        }
        hccVar.b(v68Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        ccc cccVar = this.b;
        cccVar.d = 0;
        cccVar.p = 0L;
        cccVar.q = false;
        cccVar.k = false;
        cccVar.o = false;
        cccVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
