package defpackage;
public final class is4 {
    public final v5c a;
    public w5c d;
    public bd3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public np4 l;
    public np4 m;
    public boolean n;
    public final q5c b = new q5c();
    public final i18 c = new i18();
    public final i18 j = new i18(1);
    public final i18 k = new i18();

    public is4(v5c v5cVar, w5c w5cVar, bd3 bd3Var, np4 np4Var) {
        this.a = v5cVar;
        this.d = w5cVar;
        this.e = bd3Var;
        this.m = np4Var;
        if (h8d.e(np4Var.t)) {
            this.l = np4Var;
        }
        this.d = w5cVar;
        this.e = bd3Var;
        if (this.l == null) {
            v5cVar.g(this.m);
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

    public final p5c b() {
        if (this.n) {
            q5c q5cVar = this.b;
            bd3 bd3Var = q5cVar.a;
            String str = egc.a;
            int i = bd3Var.a;
            p5c p5cVar = q5cVar.m;
            if (p5cVar == null) {
                p5c[] p5cVarArr = this.d.a.n;
                if (p5cVarArr == null) {
                    p5cVar = null;
                } else {
                    p5cVar = p5cVarArr[i];
                }
            }
            if (p5cVar != null && p5cVar.a) {
                return p5cVar;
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
        i18 i18Var;
        boolean z;
        boolean z2;
        int i3;
        p5c b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        q5c q5cVar = this.b;
        if (i4 != 0) {
            i18Var = q5cVar.n;
        } else {
            byte[] bArr = b.e;
            String str = egc.a;
            int length = bArr.length;
            i18 i18Var2 = this.k;
            i18Var2.L(length, bArr);
            i4 = bArr.length;
            i18Var = i18Var2;
        }
        int i5 = this.f;
        if (q5cVar.k && q5cVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        i18 i18Var3 = this.j;
        byte[] bArr2 = i18Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        i18Var3.N(0);
        v5c v5cVar = this.a;
        v5cVar.b(i18Var3, 1, 1);
        v5cVar.b(i18Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        i18 i18Var4 = this.c;
        if (!z) {
            i18Var4.K(8);
            byte[] bArr3 = i18Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            v5cVar.b(i18Var4, 8, 1);
            return i4 + 9;
        }
        i18 i18Var5 = q5cVar.n;
        int H = i18Var5.H();
        i18Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            i18Var4.K(i6);
            byte[] bArr4 = i18Var4.a;
            i18Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            i18Var4 = i18Var5;
        }
        v5cVar.b(i18Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        q5c q5cVar = this.b;
        q5cVar.d = 0;
        q5cVar.p = 0L;
        q5cVar.q = false;
        q5cVar.k = false;
        q5cVar.o = false;
        q5cVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
