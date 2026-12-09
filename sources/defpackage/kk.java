package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class kk implements ma4 {
    public static final int[] s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] u;
    public static final byte[] v;
    public final int b;
    public final zq3 c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public long h;
    public int j;
    public long k;
    public oa4 l;
    public jac m;
    public jac n;
    public w6a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = wkc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public kk(int i) {
        this.b = i;
        zq3 zq3Var = new zq3();
        this.c = zq3Var;
        this.n = zq3Var;
    }

    @Override
    public final int b(defpackage.na4 r28, defpackage.e31 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        return h((md3) na4Var);
    }

    @Override
    public final void d(long j, long j2) {
        long i0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        w6a w6aVar = this.o;
        if (w6aVar instanceof yu5) {
            yu5 yu5Var = (yu5) w6aVar;
            qd qdVar = yu5Var.b;
            if (qdVar.b == 0) {
                i0 = -9223372036854775807L;
            } else {
                i0 = qdVar.i0(wkc.c(yu5Var.a, j));
            }
            this.k = i0;
            if (Math.abs(this.q - i0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (w6aVar instanceof pv2)) {
            pv2 pv2Var = (pv2) w6aVar;
            this.k = ((Math.max(0L, j - pv2Var.b) << 3) * 1000000) / pv2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.l = oa4Var;
        jac m0 = oa4Var.m0(0, 1);
        this.m = m0;
        this.n = m0;
        oa4Var.A();
    }

    public final int g(md3 md3Var) {
        String str;
        boolean z;
        md3Var.f = 0;
        byte[] bArr = this.a;
        md3Var.d(bArr, 0, 1, false);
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
            throw c68.a(sb.toString(), null);
        }
        throw c68.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(md3 md3Var) {
        md3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        md3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            md3Var.l(bArr.length, false);
            return true;
        }
        md3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        md3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        md3Var.l(bArr3.length, false);
        return true;
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
