package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class kk implements za4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final mr3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public bb4 l;
    public wbc m;
    public wbc n;
    public u7a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = gmc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        mr3 mr3Var = new mr3();
        this.c = mr3Var;
        this.n = mr3Var;
    }

    @Override
    public final int b(defpackage.ab4 r28, defpackage.e31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk.b(ab4, e31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return h((yd3) ab4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long g0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        u7a u7aVar = this.o;
        if (u7aVar instanceof sv5) {
            sv5 sv5Var = (sv5) u7aVar;
            qd qdVar = sv5Var.b;
            if (qdVar.b == 0) {
                g0 = -9223372036854775807L;
            } else {
                g0 = qdVar.g0(gmc.c(sv5Var.a, j));
            }
            this.k = g0;
            if (Math.abs(this.q - g0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (u7aVar instanceof zv2)) {
            zv2 zv2Var = (zv2) u7aVar;
            this.k = ((Math.max(0L, j - zv2Var.b) << 3) * 1000000) / zv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        uu5 uu5Var = wu5.b;
        return fi9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.l = bb4Var;
        wbc m0 = bb4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        bb4Var.C();
    }

    public final int g(yd3 yd3Var) {
        String str;
        boolean z;
        yd3Var.f = 0;
        byte[] bArr = this.a;
        yd3Var.f(bArr, 0, 1, false);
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
            throw s68.a(sb.toString(), null);
        }
        throw s68.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(yd3 yd3Var) {
        yd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        yd3Var.f(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            yd3Var.l(bArr.length, false);
            return true;
        }
        yd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        yd3Var.f(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        yd3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final za4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
