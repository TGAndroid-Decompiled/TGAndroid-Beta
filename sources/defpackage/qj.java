package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class qj implements p84 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final cp3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public r84 l;
    public v5c m;
    public v5c n;
    public r2a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = egc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public qj(int i) {
        this.b = i;
        cp3 cp3Var = new cp3();
        this.c = cp3Var;
        this.n = cp3Var;
    }

    @Override
    public final int b(defpackage.q84 r28, defpackage.w11 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qj.b(q84, w11):int");
    }

    @Override
    public final boolean c(q84 q84Var) {
        return h((ob3) q84Var);
    }

    @Override
    public final void d(long j, long j2) {
        long h0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        r2a r2aVar = this.o;
        if (r2aVar instanceof or5) {
            or5 or5Var = (or5) r2aVar;
            ed edVar = or5Var.b;
            if (edVar.b == 0) {
                h0 = -9223372036854775807L;
            } else {
                h0 = edVar.h0(egc.c(or5Var.a, j));
            }
            this.k = h0;
            if (Math.abs(this.q - h0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (r2aVar instanceof st2)) {
            st2 st2Var = (st2) r2aVar;
            this.k = ((Math.max(0L, j - st2Var.b) << 3) * 1000000) / st2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        qq5 qq5Var = sq5.b;
        return yc9.e;
    }

    @Override
    public final void f(r84 r84Var) {
        this.l = r84Var;
        v5c e0 = r84Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        r84Var.C();
    }

    public final int g(ob3 ob3Var) {
        String str;
        boolean z;
        ob3Var.f = 0;
        byte[] bArr = this.a;
        ob3Var.d(bArr, 0, 1, false);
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
            throw l18.a(sb.toString(), null);
        }
        throw l18.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(ob3 ob3Var) {
        ob3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        ob3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            ob3Var.m(bArr.length, false);
            return true;
        }
        ob3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        ob3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        ob3Var.m(bArr3.length, false);
        return true;
    }

    @Override
    public final p84 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
