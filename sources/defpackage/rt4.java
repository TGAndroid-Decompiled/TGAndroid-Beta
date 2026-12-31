package defpackage;
public final class rt4 {
    public final m8f a;
    public n8f d;
    public rd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public qq4 l;
    public qq4 m;
    public boolean n;
    public final h8f b = new h8f();
    public final h48 c = new h48();
    public final h48 j = new h48(1);
    public final h48 k = new h48();

    public rt4(m8f m8fVar, n8f n8fVar, rd3 rd3Var, qq4 qq4Var) {
        this.a = m8fVar;
        this.d = n8fVar;
        this.e = rd3Var;
        this.m = qq4Var;
        if (vcg.e(qq4Var.t)) {
            this.l = qq4Var;
        }
        this.d = n8fVar;
        this.e = rd3Var;
        if (this.l == null) {
            m8fVar.g(this.m);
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

    public final g8f b() {
        if (this.n) {
            h8f h8fVar = this.b;
            rd3 rd3Var = h8fVar.a;
            String str = pjf.a;
            int i = rd3Var.a;
            g8f g8fVar = h8fVar.m;
            if (g8fVar == null) {
                g8f[] g8fVarArr = this.d.a.n;
                if (g8fVarArr == null) {
                    g8fVar = null;
                } else {
                    g8fVar = g8fVarArr[i];
                }
            }
            if (g8fVar != null && g8fVar.a) {
                return g8fVar;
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
        h48 h48Var;
        boolean z;
        boolean z2;
        int i3;
        g8f b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        h8f h8fVar = this.b;
        if (i4 != 0) {
            h48Var = h8fVar.n;
        } else {
            byte[] bArr = b.e;
            String str = pjf.a;
            int length = bArr.length;
            h48 h48Var2 = this.k;
            h48Var2.L(length, bArr);
            i4 = bArr.length;
            h48Var = h48Var2;
        }
        int i5 = this.f;
        if (h8fVar.k && h8fVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        h48 h48Var3 = this.j;
        byte[] bArr2 = h48Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        h48Var3.N(0);
        m8f m8fVar = this.a;
        m8fVar.b(h48Var3, 1, 1);
        m8fVar.b(h48Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        h48 h48Var4 = this.c;
        if (!z) {
            h48Var4.K(8);
            byte[] bArr3 = h48Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            m8fVar.b(h48Var4, 8, 1);
            return i4 + 9;
        }
        h48 h48Var5 = h8fVar.n;
        int H = h48Var5.H();
        h48Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            h48Var4.K(i6);
            byte[] bArr4 = h48Var4.a;
            h48Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            h48Var4 = h48Var5;
        }
        m8fVar.b(h48Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        h8f h8fVar = this.b;
        h8fVar.d = 0;
        h8fVar.p = 0L;
        h8fVar.q = false;
        h8fVar.k = false;
        h8fVar.o = false;
        h8fVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
