package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class kk implements bb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final or3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public db4 l;
    public dcc m;
    public dcc n;
    public x7a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = nmc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        or3 or3Var = new or3();
        this.c = or3Var;
        this.n = or3Var;
    }

    @Override
    public final int b(defpackage.cb4 r28, defpackage.e31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk.b(cb4, e31):int");
    }

    @Override
    public final boolean c(cb4 cb4Var) {
        return h((yd3) cb4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long g0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        x7a x7aVar = this.o;
        if (x7aVar instanceof uv5) {
            uv5 uv5Var = (uv5) x7aVar;
            qd qdVar = uv5Var.b;
            if (qdVar.b == 0) {
                g0 = -9223372036854775807L;
            } else {
                g0 = qdVar.g0(nmc.c(uv5Var.a, j));
            }
            this.k = g0;
            if (Math.abs(this.q - g0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (x7aVar instanceof zv2)) {
            zv2 zv2Var = (zv2) x7aVar;
            this.k = ((Math.max(0L, j - zv2Var.b) << 3) * 1000000) / zv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        wu5 wu5Var = yu5.b;
        return ii9.e;
    }

    @Override
    public final void f(db4 db4Var) {
        this.l = db4Var;
        dcc m0 = db4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        db4Var.C();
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
            throw v68.a(sb.toString(), null);
        }
        throw v68.a("Invalid padding bits for frame header " + ((int) b), null);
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
    public final bb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
