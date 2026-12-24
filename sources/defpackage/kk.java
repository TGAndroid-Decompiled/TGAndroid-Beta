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
    public final sr3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public bb4 l;
    public wec m;
    public wec n;
    public v9a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = spc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        sr3 sr3Var = new sr3();
        this.c = sr3Var;
        this.n = sr3Var;
    }

    @Override
    public final int b(defpackage.ab4 r28, defpackage.b31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk.b(ab4, b31):int");
    }

    @Override
    public final boolean c(ab4 ab4Var) {
        return h((sd3) ab4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long h0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        v9a v9aVar = this.o;
        if (v9aVar instanceof hw5) {
            hw5 hw5Var = (hw5) v9aVar;
            qd qdVar = hw5Var.b;
            if (qdVar.b == 0) {
                h0 = -9223372036854775807L;
            } else {
                h0 = qdVar.h0(spc.c(hw5Var.a, j));
            }
            this.k = h0;
            if (Math.abs(this.q - h0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (v9aVar instanceof xv2)) {
            xv2 xv2Var = (xv2) v9aVar;
            this.k = ((Math.max(0L, j - xv2Var.b) << 3) * 1000000) / xv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        jv5 jv5Var = lv5.b;
        return gk9.e;
    }

    @Override
    public final void f(bb4 bb4Var) {
        this.l = bb4Var;
        wec r0 = bb4Var.r0(0, 1);
        this.m = r0;
        this.n = r0;
        bb4Var.j0();
    }

    public final int g(sd3 sd3Var) {
        String str;
        boolean z;
        sd3Var.f = 0;
        byte[] bArr = this.a;
        sd3Var.d(bArr, 0, 1, false);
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
            throw p88.a(sb.toString(), null);
        }
        throw p88.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(sd3 sd3Var) {
        sd3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        sd3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            sd3Var.m(bArr.length, false);
            return true;
        }
        sd3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        sd3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        sd3Var.m(bArr3.length, false);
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
