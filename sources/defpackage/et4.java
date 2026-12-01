package defpackage;
public final class et4 {
    public final x6c a;
    public y6c d;
    public vd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public jq4 l;
    public jq4 m;
    public boolean n;
    public final s6c b = new s6c();
    public final j28 c = new j28();
    public final j28 j = new j28(1);
    public final j28 k = new j28();

    public et4(x6c x6cVar, y6c y6cVar, vd3 vd3Var, jq4 jq4Var) {
        this.a = x6cVar;
        this.d = y6cVar;
        this.e = vd3Var;
        this.m = jq4Var;
        if (h9d.e(jq4Var.t)) {
            this.l = jq4Var;
        }
        this.d = y6cVar;
        this.e = vd3Var;
        if (this.l == null) {
            x6cVar.g(this.m);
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

    public final r6c b() {
        if (this.n) {
            s6c s6cVar = this.b;
            vd3 vd3Var = s6cVar.a;
            String str = ghc.a;
            int i = vd3Var.a;
            r6c r6cVar = s6cVar.m;
            if (r6cVar == null) {
                r6c[] r6cVarArr = this.d.a.n;
                if (r6cVarArr == null) {
                    r6cVar = null;
                } else {
                    r6cVar = r6cVarArr[i];
                }
            }
            if (r6cVar != null && r6cVar.a) {
                return r6cVar;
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
        j28 j28Var;
        boolean z;
        boolean z2;
        int i3;
        r6c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        s6c s6cVar = this.b;
        if (i4 != 0) {
            j28Var = s6cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = ghc.a;
            int length = bArr.length;
            j28 j28Var2 = this.k;
            j28Var2.L(length, bArr);
            i4 = bArr.length;
            j28Var = j28Var2;
        }
        int i5 = this.f;
        if (s6cVar.k && s6cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        j28 j28Var3 = this.j;
        byte[] bArr2 = j28Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        j28Var3.N(0);
        x6c x6cVar = this.a;
        x6cVar.b(j28Var3, 1, 1);
        x6cVar.b(j28Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        j28 j28Var4 = this.c;
        if (!z) {
            j28Var4.K(8);
            byte[] bArr3 = j28Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            x6cVar.b(j28Var4, 8, 1);
            return i4 + 9;
        }
        j28 j28Var5 = s6cVar.n;
        int H = j28Var5.H();
        j28Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            j28Var4.K(i6);
            byte[] bArr4 = j28Var4.a;
            j28Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            j28Var4 = j28Var5;
        }
        x6cVar.b(j28Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        s6c s6cVar = this.b;
        s6cVar.d = 0;
        s6cVar.p = 0L;
        s6cVar.q = false;
        s6cVar.k = false;
        s6cVar.o = false;
        s6cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
