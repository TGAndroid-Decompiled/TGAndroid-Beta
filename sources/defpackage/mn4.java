package defpackage;

import java.util.List;
public final class mn4 implements ma4 {
    public oa4 f;
    public jac g;
    public xl7 i;
    public on4 j;
    public int k;
    public int l;
    public ln4 m;
    public int n;
    public long o;
    public final byte[] a = new byte[42];
    public final z58 b = new z58(0, new byte[32768]);
    public final boolean c = false;
    public final boolean d = false;
    public final e31 e = new Object();
    public byte h = 0;

    @Override
    public final int b(defpackage.na4 r32, defpackage.e31 r33) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn4.b(na4, e31):int");
    }

    @Override
    public final boolean c(na4 na4Var) {
        md3 md3Var = (md3) na4Var;
        bve.a(md3Var, false, false);
        z58 z58Var = new z58(4);
        md3Var.d(z58Var.a, 0, 4, false);
        if (z58Var.C() != 1716281667) {
            return false;
        }
        return true;
    }

    @Override
    public final void d(long j, long j2) {
        long j3 = 0;
        if (j == 0) {
            this.h = (byte) 0;
        } else {
            ln4 ln4Var = this.m;
            if (ln4Var != null) {
                ln4Var.d(j2);
            }
        }
        if (j2 != 0) {
            j3 = -1;
        }
        this.o = j3;
        this.n = 0;
        this.b.K(0);
    }

    @Override
    public final List e() {
        au5 au5Var = cu5.b;
        return mh9.e;
    }

    @Override
    public final void f(oa4 oa4Var) {
        this.f = oa4Var;
        this.g = oa4Var.m0(0, 1);
        oa4Var.A();
    }

    @Override
    public final ma4 a() {
        return this;
    }

    @Override
    public final void release() {
    }
}
