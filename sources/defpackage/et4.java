package defpackage;
public final class et4 {
    public final c7c a;
    public d7c d;
    public vd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public jq4 l;
    public jq4 m;
    public boolean n;
    public final x6c b = new x6c();
    public final n28 c = new n28();
    public final n28 j = new n28(1);
    public final n28 k = new n28();

    public et4(c7c c7cVar, d7c d7cVar, vd3 vd3Var, jq4 jq4Var) {
        this.a = c7cVar;
        this.d = d7cVar;
        this.e = vd3Var;
        this.m = jq4Var;
        if (l9d.e(jq4Var.t)) {
            this.l = jq4Var;
        }
        this.d = d7cVar;
        this.e = vd3Var;
        if (this.l == null) {
            c7cVar.g(this.m);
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

    public final w6c b() {
        if (this.n) {
            x6c x6cVar = this.b;
            vd3 vd3Var = x6cVar.a;
            String str = mhc.a;
            int i = vd3Var.a;
            w6c w6cVar = x6cVar.m;
            if (w6cVar == null) {
                w6c[] w6cVarArr = this.d.a.n;
                if (w6cVarArr == null) {
                    w6cVar = null;
                } else {
                    w6cVar = w6cVarArr[i];
                }
            }
            if (w6cVar != null && w6cVar.a) {
                return w6cVar;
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
        n28 n28Var;
        boolean z;
        boolean z2;
        int i3;
        w6c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        x6c x6cVar = this.b;
        if (i4 != 0) {
            n28Var = x6cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = mhc.a;
            int length = bArr.length;
            n28 n28Var2 = this.k;
            n28Var2.L(length, bArr);
            i4 = bArr.length;
            n28Var = n28Var2;
        }
        int i5 = this.f;
        if (x6cVar.k && x6cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        n28 n28Var3 = this.j;
        byte[] bArr2 = n28Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        n28Var3.N(0);
        c7c c7cVar = this.a;
        c7cVar.b(n28Var3, 1, 1);
        c7cVar.b(n28Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        n28 n28Var4 = this.c;
        if (!z) {
            n28Var4.K(8);
            byte[] bArr3 = n28Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            c7cVar.b(n28Var4, 8, 1);
            return i4 + 9;
        }
        n28 n28Var5 = x6cVar.n;
        int H = n28Var5.H();
        n28Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            n28Var4.K(i6);
            byte[] bArr4 = n28Var4.a;
            n28Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            n28Var4 = n28Var5;
        }
        c7cVar.b(n28Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        x6c x6cVar = this.b;
        x6cVar.d = 0;
        x6cVar.p = 0L;
        x6cVar.q = false;
        x6cVar.k = false;
        x6cVar.o = false;
        x6cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
