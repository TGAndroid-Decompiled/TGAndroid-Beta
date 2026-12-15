package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class kk implements cb4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final pr3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public eb4 l;
    public fcc m;
    public fcc n;
    public y7a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = pmc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        pr3 pr3Var = new pr3();
        this.c = pr3Var;
        this.n = pr3Var;
    }

    @Override
    public final int b(defpackage.db4 r28, defpackage.e31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk.b(db4, e31):int");
    }

    @Override
    public final boolean c(db4 db4Var) {
        return h((yd3) db4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long g0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        y7a y7aVar = this.o;
        if (y7aVar instanceof vv5) {
            vv5 vv5Var = (vv5) y7aVar;
            qd qdVar = vv5Var.b;
            if (qdVar.b == 0) {
                g0 = -9223372036854775807L;
            } else {
                g0 = qdVar.g0(pmc.c(vv5Var.a, j));
            }
            this.k = g0;
            if (Math.abs(this.q - g0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (y7aVar instanceof zv2)) {
            zv2 zv2Var = (zv2) y7aVar;
            this.k = ((Math.max(0L, j - zv2Var.b) << 3) * 1000000) / zv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        xu5 xu5Var = zu5.b;
        return ji9.e;
    }

    @Override
    public final void f(eb4 eb4Var) {
        this.l = eb4Var;
        fcc m0 = eb4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        eb4Var.C();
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
            throw w68.a(sb.toString(), null);
        }
        throw w68.a("Invalid padding bits for frame header " + ((int) b), null);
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
    public final cb4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
