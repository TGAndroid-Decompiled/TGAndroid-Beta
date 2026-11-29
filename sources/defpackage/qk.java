package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
public final class qk implements h94 {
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
    public j94 l;
    public y4c m;
    public y4c n;
    public s1a o;
    public boolean p;
    public long q;
    public boolean r;
    public final byte[] a = new byte[1];
    public int i = -1;

    static {
        String str = ifc.a;
        Charset charset = StandardCharsets.UTF_8;
        u = "#!AMR\n".getBytes(charset);
        v = "#!AMR-WB\n".getBytes(charset);
    }

    public qk(int i) {
        this.b = i;
        wp3 wp3Var = new wp3();
        this.c = wp3Var;
        this.n = wp3Var;
    }

    @Override
    public final int b(defpackage.i94 r28, defpackage.v21 r29) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qk.b(i94, v21):int");
    }

    @Override
    public final boolean c(i94 i94Var) {
        return h((kc3) i94Var);
    }

    @Override
    public final void d(long j, long j2) {
        long h0;
        this.e = 0L;
        this.f = 0;
        this.g = 0;
        this.q = j2;
        s1a s1aVar = this.o;
        if (s1aVar instanceof gr5) {
            gr5 gr5Var = (gr5) s1aVar;
            ee eeVar = gr5Var.b;
            if (eeVar.b == 0) {
                h0 = -9223372036854775807L;
            } else {
                h0 = eeVar.h0(ifc.c(gr5Var.a, j));
            }
            this.k = h0;
            if (Math.abs(this.q - h0) < 20000) {
                return;
            }
            this.p = true;
            this.n = this.c;
        } else if (j != 0 && (s1aVar instanceof ou2)) {
            ou2 ou2Var = (ou2) s1aVar;
            this.k = ((Math.max(0L, j - ou2Var.b) << 3) * 1000000) / ou2Var.e;
        } else {
            this.k = 0L;
        }
    }

    @Override
    public final List e() {
        iq5 iq5Var = kq5.b;
        return bc9.e;
    }

    @Override
    public final void f(j94 j94Var) {
        this.l = j94Var;
        y4c e0 = j94Var.e0(0, 1);
        this.m = e0;
        this.n = e0;
        j94Var.B();
    }

    public final int g(kc3 kc3Var) {
        String str;
        boolean z;
        kc3Var.f = 0;
        byte[] bArr = this.a;
        kc3Var.d(bArr, 0, 1, false);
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
            throw q08.a(sb.toString(), null);
        }
        throw q08.a("Invalid padding bits for frame header " + ((int) b), null);
    }

    public final boolean h(kc3 kc3Var) {
        kc3Var.f = 0;
        byte[] bArr = u;
        byte[] bArr2 = new byte[bArr.length];
        kc3Var.d(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.d = false;
            kc3Var.m(bArr.length, false);
            return true;
        }
        kc3Var.f = 0;
        byte[] bArr3 = v;
        byte[] bArr4 = new byte[bArr3.length];
        kc3Var.d(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.d = true;
        kc3Var.m(bArr3.length, false);
        return true;
    }

    @Override
    public final h94 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
