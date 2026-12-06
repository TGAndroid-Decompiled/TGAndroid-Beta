package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class ek implements ia4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final wq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public ka4 l;
    public p9c m;
    public p9c n;
    public c6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = dkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ek(int i) {
        this.b = i;
        wq3 wq3Var = new wq3();
        this.c = wq3Var;
        this.n = wq3Var;
    }

    @Override
    public final int b(defpackage.ja4 r28, defpackage.z21 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ek.b(ja4, z21):int");
    }

    @Override
    public final boolean c(ja4 ja4Var) {
        return h((hd3) ja4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long i0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        c6a c6aVar = this.o;
        if (c6aVar instanceof ut5) {
            ut5 ut5Var = (ut5) c6aVar;
            rd rdVar = ut5Var.b;
            if (rdVar.b == 0) {
                i0 = -9223372036854775807L;
            } else {
                i0 = rdVar.i0(dkc.c(ut5Var.a, j));
            }
            this.k = i0;
            if (Math.abs(this.q - i0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (c6aVar instanceof jv2)) {
            jv2 jv2Var = (jv2) c6aVar;
            this.k = ((Math.max(0L, j - jv2Var.b) << 3) * 1000000) / jv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        ws5 ws5Var = ys5.b;
        return ig9.e;
    }

    @Override
    public final void f(ka4 ka4Var) {
        this.l = ka4Var;
        p9c a0 = ka4Var.a0(0, 1);
        this.m = a0;
        this.n = a0;
        ka4Var.B();
    }

    public final int g(hd3 hd3Var) {
        String str;
        boolean z;
        hd3Var.f = 0;
        byte[] bArr = this.a;
        hd3Var.d(bArr, 0, 1, false);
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
            throw u48.a(sb.toString(), null);
        }
        throw u48.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(hd3 hd3Var) {
        hd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        hd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            hd3Var.l(bArr.length, false);
            return true;
        }
        hd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        hd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        hd3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final ia4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
