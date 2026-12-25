package defpackage;
public final class k05 {
    public final llc a;
    public mlc d;
    public ji3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public gx4 l;
    public gx4 m;
    public boolean n;
    public final glc b = new glc();
    public final yd8 c = new yd8();
    public final yd8 j = new yd8(1);
    public final yd8 k = new yd8();

    public k05(llc llcVar, mlc mlcVar, ji3 ji3Var, gx4 gx4Var) {
        this.a = llcVar;
        this.d = mlcVar;
        this.e = ji3Var;
        this.m = gx4Var;
        if (mqd.e(gx4Var.t)) {
            this.l = gx4Var;
        }
        this.d = mlcVar;
        this.e = ji3Var;
        if (this.l == null) {
            llcVar.g(this.m);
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

    public final flc b() {
        if (this.n) {
            glc glcVar = this.b;
            ji3 ji3Var = glcVar.a;
            String str = swc.a;
            int i = ji3Var.a;
            flc flcVar = glcVar.m;
            if (flcVar == null) {
                flc[] flcVarArr = this.d.a.n;
                if (flcVarArr == null) {
                    flcVar = null;
                } else {
                    flcVar = flcVarArr[i];
                }
            }
            if (flcVar != null && flcVar.a) {
                return flcVar;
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
        yd8 yd8Var;
        boolean z;
        boolean z2;
        int i3;
        flc b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        glc glcVar = this.b;
        if (i4 != 0) {
            yd8Var = glcVar.n;
        } else {
            byte[] bArr = b.e;
            String str = swc.a;
            int length = bArr.length;
            yd8 yd8Var2 = this.k;
            yd8Var2.L(length, bArr);
            i4 = bArr.length;
            yd8Var = yd8Var2;
        }
        int i5 = this.f;
        if (glcVar.k && glcVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        yd8 yd8Var3 = this.j;
        byte[] bArr2 = yd8Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        yd8Var3.N(0);
        llc llcVar = this.a;
        llcVar.b(yd8Var3, 1, 1);
        llcVar.b(yd8Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        yd8 yd8Var4 = this.c;
        if (!z) {
            yd8Var4.K(8);
            byte[] bArr3 = yd8Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            llcVar.b(yd8Var4, 8, 1);
            return i4 + 9;
        }
        yd8 yd8Var5 = glcVar.n;
        int H = yd8Var5.H();
        yd8Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            yd8Var4.K(i6);
            byte[] bArr4 = yd8Var4.a;
            yd8Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            yd8Var4 = yd8Var5;
        }
        llcVar.b(yd8Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        glc glcVar = this.b;
        glcVar.d = 0;
        glcVar.p = 0L;
        glcVar.q = false;
        glcVar.k = false;
        glcVar.o = false;
        glcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
