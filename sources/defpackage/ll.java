package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class ll implements tf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final lv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public vf4 l;
    public vmc m;
    public vmc n;
    public iha o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = ayc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ll(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        lv3 lv3Var = new lv3();
        this.c = lv3Var;
        this.n = lv3Var;
    }

    @Override
    public final int b(defpackage.uf4 r28, defpackage.w41 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll.b(uf4, w41):int");
    }

    @Override
    public final boolean c(uf4 uf4Var) {
        return h((xg3) uf4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long n0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        iha ihaVar = this.o;
        if (ihaVar instanceof z16) {
            z16 z16Var = (z16) ihaVar;
            re reVar = z16Var.b;
            if (reVar.b == 0) {
                n0 = -9223372036854775807L;
            } else {
                n0 = reVar.n0(ayc.c(z16Var.a, j));
            }
            this.k = n0;
            if (Math.abs(this.q - n0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (ihaVar instanceof hy2)) {
            hy2 hy2Var = (hy2) ihaVar;
            this.k = ((Math.max(0L, j - hy2Var.b) << 3) * 1000000) / hy2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        bw4 bw4Var = b16.b;
        return zq9.e;
    }

    @Override
    public final void f(vf4 vf4Var) {
        this.l = vf4Var;
        vmc n1 = vf4Var.n1(0, 1);
        this.m = n1;
        this.n = n1;
        vf4Var.a0();
    }

    public final int g(xg3 xg3Var) {
        String str;
        boolean z;
        xg3Var.f = 0;
        byte[] bArr = this.a;
        xg3Var.h(bArr, 0, 1, false);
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
            throw bf8.a(sb.toString(), null);
        }
        throw bf8.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(xg3 xg3Var) {
        xg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        xg3Var.h(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            xg3Var.i(bArr.length, false);
            return true;
        }
        xg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        xg3Var.h(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        xg3Var.i(bArr3.length, false);
        return true;
    }

    @Override
    public final tf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
