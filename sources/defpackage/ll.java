package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class ll implements rf4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final byte[] a;
    public final int b;
    public final jv3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int i;
    public int j;
    public long k;
    public tf4 l;
    public llc m;
    public llc n;
    public iga o;
    public boolean p;
    public long q;
    public boolean r;

    static {
        String str = swc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public ll(int i) {
        this.b = (i & 2) != 0 ? i | 1 : i;
        this.a = new byte[1];
        this.i = -1;
        jv3 jv3Var = new jv3();
        this.c = jv3Var;
        this.n = jv3Var;
    }

    @Override
    public final int b(defpackage.sf4 r28, defpackage.u41 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll.b(sf4, u41):int");
    }

    @Override
    public final boolean c(sf4 sf4Var) {
        return h((vg3) sf4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long n0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        iga igaVar = this.o;
        if (igaVar instanceof v16) {
            v16 v16Var = (v16) igaVar;
            re reVar = v16Var.b;
            if (reVar.b == 0) {
                n0 = -9223372036854775807L;
            } else {
                n0 = reVar.n0(swc.c(v16Var.a, j));
            }
            this.k = n0;
            if (Math.abs(this.q - n0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (igaVar instanceof fy2)) {
            fy2 fy2Var = (fy2) igaVar;
            this.k = ((Math.max(0L, j - fy2Var.b) << 3) * 1000000) / fy2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        zv4 zv4Var = x06.b;
        return zp9.e;
    }

    @Override
    public final void f(tf4 tf4Var) {
        this.l = tf4Var;
        llc m1 = tf4Var.m1(0, 1);
        this.m = m1;
        this.n = m1;
        tf4Var.Z();
    }

    public final int g(vg3 vg3Var) {
        String str;
        boolean z;
        vg3Var.f = 0;
        byte[] bArr = this.a;
        vg3Var.h(bArr, 0, 1, false);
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
            throw be8.a(sb.toString(), null);
        }
        throw be8.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(vg3 vg3Var) {
        vg3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        vg3Var.h(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            vg3Var.i(bArr.length, false);
            return true;
        }
        vg3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        vg3Var.h(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        vg3Var.i(bArr3.length, false);
        return true;
    }

    @Override
    public final rf4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
