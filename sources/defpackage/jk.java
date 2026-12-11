package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class jk implements la4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final yq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public na4 l;
    public dac m;
    public dac n;
    public q6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = nkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public jk(int i) {
        this.b = i;
        yq3 yq3Var = new yq3();
        this.c = yq3Var;
        this.n = yq3Var;
    }

    @Override
    public final int b(defpackage.ma4 r28, defpackage.e31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jk.b(ma4, e31):int");
    }

    @Override
    public final boolean c(ma4 ma4Var) {
        return h((kd3) ma4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long i0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        q6a q6aVar = this.o;
        if (q6aVar instanceof xu5) {
            xu5 xu5Var = (xu5) q6aVar;
            pd pdVar = xu5Var.b;
            if (pdVar.b == 0) {
                i0 = -9223372036854775807L;
            } else {
                i0 = pdVar.i0(nkc.c(xu5Var.a, j));
            }
            this.k = i0;
            if (Math.abs(this.q - i0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (q6aVar instanceof nv2)) {
            nv2 nv2Var = (nv2) q6aVar;
            this.k = ((Math.max(0L, j - nv2Var.b) << 3) * 1000000) / nv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        zt5 zt5Var = bu5.b;
        return dh9.e;
    }

    @Override
    public final void f(na4 na4Var) {
        this.l = na4Var;
        dac o0 = na4Var.o0(0, 1);
        this.m = o0;
        this.n = o0;
        na4Var.B();
    }

    public final int g(kd3 kd3Var) {
        String str;
        boolean z;
        kd3Var.f = 0;
        byte[] bArr = this.a;
        kd3Var.d(bArr, 0, 1, false);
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
            throw r58.a(sb.toString(), null);
        }
        throw r58.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(kd3 kd3Var) {
        kd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        kd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            kd3Var.l(bArr.length, false);
            return true;
        }
        kd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        kd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        kd3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final la4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
