package defpackage;
public final class mv4 {
    public final wec a;
    public xec d;
    public hf3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public is4 l;
    public is4 m;
    public boolean n;
    public final rec b = new rec();
    public final m88 c = new m88();
    public final m88 j = new m88(1);
    public final m88 k = new m88();

    public mv4(wec wecVar, xec xecVar, hf3 hf3Var, is4 is4Var) {
        this.a = wecVar;
        this.d = xecVar;
        this.e = hf3Var;
        this.m = is4Var;
        if (nkc.f(is4Var.t)) {
            this.l = is4Var;
        }
        this.d = xecVar;
        this.e = hf3Var;
        if (this.l == null) {
            wecVar.g(this.m);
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

    public final qec b() {
        if (this.n) {
            rec recVar = this.b;
            hf3 hf3Var = recVar.a;
            String str = spc.a;
            int i = hf3Var.a;
            qec qecVar = recVar.m;
            if (qecVar == null) {
                qec[] qecVarArr = this.d.a.n;
                if (qecVarArr == null) {
                    qecVar = null;
                } else {
                    qecVar = qecVarArr[i];
                }
            }
            if (qecVar != null && qecVar.a) {
                return qecVar;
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
        m88 m88Var;
        boolean z;
        boolean z2;
        int i3;
        qec b = b();
        if (b == null) {
            return 0;
        }
        int i4 = b.d;
        rec recVar = this.b;
        if (i4 != 0) {
            m88Var = recVar.n;
        } else {
            byte[] bArr = b.e;
            String str = spc.a;
            int length = bArr.length;
            m88 m88Var2 = this.k;
            m88Var2.L(length, bArr);
            i4 = bArr.length;
            m88Var = m88Var2;
        }
        int i5 = this.f;
        if (recVar.k && recVar.l[i5]) {
            z = true;
        } else {
            z = false;
        }
        if (!z && i2 == 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        m88 m88Var3 = this.j;
        byte[] bArr2 = m88Var3.a;
        if (z2) {
            i3 = 128;
        } else {
            i3 = 0;
        }
        bArr2[0] = (byte) (i3 | i4);
        m88Var3.N(0);
        wec wecVar = this.a;
        wecVar.b(m88Var3, 1, 1);
        wecVar.b(m88Var, i4, 1);
        if (!z2) {
            return i4 + 1;
        }
        m88 m88Var4 = this.c;
        if (!z) {
            m88Var4.K(8);
            byte[] bArr3 = m88Var4.a;
            bArr3[0] = 0;
            bArr3[1] = 1;
            bArr3[2] = 0;
            bArr3[3] = (byte) (i2 & 255);
            bArr3[4] = (byte) ((i >> 24) & 255);
            bArr3[5] = (byte) ((i >> 16) & 255);
            bArr3[6] = (byte) ((i >> 8) & 255);
            bArr3[7] = (byte) (i & 255);
            wecVar.b(m88Var4, 8, 1);
            return i4 + 9;
        }
        m88 m88Var5 = recVar.n;
        int H = m88Var5.H();
        m88Var5.O(-2);
        int i6 = (H * 6) + 2;
        if (i2 != 0) {
            m88Var4.K(i6);
            byte[] bArr4 = m88Var4.a;
            m88Var5.k(0, i6, bArr4);
            int i7 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i2;
            bArr4[2] = (byte) ((i7 >> 8) & 255);
            bArr4[3] = (byte) (i7 & 255);
        } else {
            m88Var4 = m88Var5;
        }
        wecVar.b(m88Var4, i6, 1);
        return i4 + 1 + i6;
    }

    public final void e() {
        rec recVar = this.b;
        recVar.d = 0;
        recVar.p = 0L;
        recVar.q = false;
        recVar.k = false;
        recVar.o = false;
        recVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
