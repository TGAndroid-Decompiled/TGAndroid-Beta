package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class lk implements pe4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final eu3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public re4 l;
    public rkc m;
    public rkc n;
    public sfa o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ovc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public lk(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        eu3 eu3Var = new eu3();
        this.c = eu3Var;
        this.n = eu3Var;
    }

    @Override
    public final int b(defpackage.qe4 r28, defpackage.w31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lk.b(qe4, w31):int");
    }

    @Override
    public final boolean c(qe4 qe4Var) {
        return h((tf3) qe4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long n0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        sfa sfaVar = this.o;
        if (sfaVar instanceof s06) {
            s06 s06Var = (s06) sfaVar;
            rd rdVar = s06Var.b;
            if (rdVar.b == 0) {
                n0 = -9223372036854775807L;
            } else {
                n0 = rdVar.n0(ovc.c(s06Var.a, j));
            }
            this.k = n0;
            if (Math.abs(this.q - n0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (sfaVar instanceof ex2)) {
            ex2 ex2Var = (ex2) sfaVar;
            this.k = ((Math.max(0L, j - ex2Var.b) << 3) * 1000000) / ex2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        xu4 xu4Var = uz5.b;
        return hp9.e;
    }

    @Override
    public final void f(re4 re4Var) {
        this.l = re4Var;
        rkc I1 = re4Var.I1(0, 1);
        this.m = I1;
        this.n = I1;
        re4Var.E0();
    }

    public final int g(tf3 tf3Var) {
        String str;
        boolean z;
        tf3Var.f = 0;
        byte[] bArr = this.a;
        tf3Var.l(bArr, 0, 1, false);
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
            throw md8.a(sb.toString(), null);
        }
        throw md8.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(tf3 tf3Var) {
        tf3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        tf3Var.l(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            tf3Var.h(bArr.length, false);
            return true;
        }
        tf3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        tf3Var.l(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        tf3Var.h(bArr3.length, false);
        return true;
    }

    @Override
    public final pe4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
