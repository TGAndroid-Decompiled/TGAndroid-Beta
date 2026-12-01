package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class pj implements l94 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final wp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public n94 l;
    public a7c m;
    public a7c n;
    public t3a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = jhc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public pj(int i) {
        this.b = i;
        wp3 wp3Var = new wp3();
        this.c = wp3Var;
        this.n = wp3Var;
    }

    @Override
    public final int b(defpackage.m94 r28, defpackage.h21 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pj.b(m94, h21):int");
    }

    @Override
    public final boolean c(m94 m94Var) {
        return h((ic3) m94Var);
    }

    @Override
    public final void d(long j, long j2) {
        long h0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        t3a t3aVar = this.o;
        if (t3aVar instanceof ls5) {
            ls5 ls5Var = (ls5) t3aVar;
            dd ddVar = ls5Var.b;
            if (ddVar.b == 0) {
                h0 = -9223372036854775807L;
            } else {
                h0 = ddVar.h0(jhc.c(ls5Var.a, j));
            }
            this.k = h0;
            if (Math.abs(this.q - h0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (t3aVar instanceof mu2)) {
            mu2 mu2Var = (mu2) t3aVar;
            this.k = ((Math.max(0L, j - mu2Var.b) << 3) * 1000000) / mu2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        nr5 nr5Var = pr5.b;
        return ce9.e;
    }

    @Override
    public final void f(n94 n94Var) {
        this.l = n94Var;
        a7c c0 = n94Var.c0(0, 1);
        this.m = c0;
        this.n = c0;
        n94Var.B();
    }

    public final int g(ic3 ic3Var) {
        String str;
        boolean z;
        ic3Var.f = 0;
        byte[] bArr = this.a;
        ic3Var.d(bArr, 0, 1, false);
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
            throw p28.a(sb.toString(), null);
        }
        throw p28.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(ic3 ic3Var) {
        ic3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ic3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ic3Var.l(bArr.length, false);
            return true;
        }
        ic3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ic3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ic3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final l94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
