package defpackage;
public final class hw4 {
    public final e0f a;
    public f0f d;
    public jf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public et4 l;
    public et4 m;
    public boolean n;
    public final zze b = new zze();
    public final r88 c = new r88();
    public final r88 j = new r88(1);
    public final r88 k = new r88();

    public hw4(e0f e0fVar, f0f f0fVar, jf3 jf3Var, et4 et4Var) {
        this.a = e0fVar;
        this.d = f0fVar;
        this.e = jf3Var;
        this.m = et4Var;
        if (f5g.e(et4Var.t)) {
            this.l = et4Var;
        }
        this.d = f0fVar;
        this.e = jf3Var;
        if (this.l == null) {
            e0fVar.g(this.m);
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

    public final yze b() {
        if (this.n) {
            zze zzeVar = this.b;
            jf3 jf3Var = zzeVar.a;
            String str = lbf.a;
            int i = jf3Var.a;
            yze yzeVar = zzeVar.m;
            if (yzeVar == null) {
                yze[] yzeVarArr = this.d.a.n;
                if (yzeVarArr == null) {
                    yzeVar = null;
                } else {
                    yzeVar = yzeVarArr[i];
                }
            }
            if (yzeVar != null && yzeVar.a) {
                return yzeVar;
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
        r88 r88Var;
        boolean z;
        boolean z2;
        int i3;
        yze b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        zze zzeVar = this.b;
        if (i4 != 0) {
            r88Var = zzeVar.n;
        } else {
            byte[] bArr = b.e;
            String str = lbf.a;
            int length = bArr.length;
            r88 r88Var2 = this.k;
            r88Var2.L(length, bArr);
            i4 = bArr.length;
            r88Var = r88Var2;
        }
        int i5 = this.f;
        if (zzeVar.k && zzeVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        r88 r88Var3 = this.j;
        byte[] bArr2 = r88Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        r88Var3.N(0);
        e0f e0fVar = this.a;
        e0fVar.b(r88Var3, 1, 1);
        e0fVar.b(r88Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        r88 r88Var4 = this.c;
        if (!z) {
            r88Var4.K(8);
            byte[] bArr3 = r88Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            e0fVar.b(r88Var4, 8, 1);
            return i4 + 9;
        }
        r88 r88Var5 = zzeVar.n;
        int H = r88Var5.H();
        r88Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            r88Var4.K(i6);
            byte[] bArr4 = r88Var4.a;
            r88Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            r88Var4 = r88Var5;
        }
        e0fVar.b(r88Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        zze zzeVar = this.b;
        zzeVar.d = 0;
        zzeVar.p = 0L;
        zzeVar.q = false;
        zzeVar.k = false;
        zzeVar.o = false;
        zzeVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
