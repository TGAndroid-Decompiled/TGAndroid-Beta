package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class jl implements mf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final fv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public of4 l;
    public z5e m;
    public z5e n;
    public aha o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ghe.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public jl(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        fv3 fv3Var = new fv3();
        this.c = fv3Var;
        this.n = fv3Var;
    }

    @Override
    public final int b(defpackage.nf4 r28, defpackage.q41 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jl.b(nf4, q41):int");
    }

    @Override
    public final boolean c(nf4 nf4Var) {
        return h((pg3) nf4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long n0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        aha ahaVar = this.o;
        if (ahaVar instanceof r16) {
            r16 r16Var = (r16) ahaVar;
            re reVar = r16Var.b;
            if (reVar.b == 0) {
                n0 = -9223372036854775807L;
            } else {
                n0 = reVar.n0(ghe.c(r16Var.a, j));
            }
            this.k = n0;
            if (Math.abs(this.q - n0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (ahaVar instanceof zx2)) {
            zx2 zx2Var = (zx2) ahaVar;
            this.k = ((Math.max(0L, j - zx2Var.b) << 3) * 1000000) / zx2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        vv4 vv4Var = t06.b;
        return tq9.e;
    }

    @Override
    public final void f(of4 of4Var) {
        this.l = of4Var;
        z5e E0 = of4Var.E0(0, 1);
        this.m = E0;
        this.n = E0;
        of4Var.S();
    }

    public final int g(pg3 pg3Var) {
        String str;
        boolean z;
        pg3Var.f = 0;
        byte[] bArr = this.a;
        pg3Var.e(bArr, 0, 1, false);
        byte b = bArr[0];
        if ((b & 131) <= 0) {
            int i = (b >> 3) & 15;
            if (i >= 0 && i <= 15 && (!(z = this.d) ? i < 12 || i > 14 : i < 10 || i > 13)) {
                if (z) {
                    return t[i];
                }
                return s[i];
            }
            StringBuilder sb = new StringBuilder("Illegal AMR ");
            if (this.d) {
                str = "WB";
            } else {
                str = "NB";
            }
            sb.append(str);
            sb.append(" frame type ");
            sb.append(i);
            throw we8.a(sb.toString(), null);
        }
        throw we8.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(pg3 pg3Var) {
        pg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        pg3Var.e(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            pg3Var.j(bArr.length, false);
            return true;
        }
        pg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        pg3Var.e(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        pg3Var.j(bArr3.length, false);
        return true;
    }

    @Override
    public final mf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
