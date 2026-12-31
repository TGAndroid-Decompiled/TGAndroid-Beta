package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
public final class cmf implements pa5 {
    public final dnf a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public cmf(dnf dnfVar, int i, long j) {
        this.a = dnfVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final Surface a() {
        return this.a.k(this.b);
    }

    @Override
    public final ia3 b() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void c(tw3 tw3Var, long j, qq4 qq4Var, boolean z) {
        boolean z2;
        int i;
        String scheme;
        sw6 sw6Var = tw3Var.a.b;
        if (sw6Var == null || (scheme = sw6Var.a.getScheme()) == null) {
            z2 = false;
        } else {
            z2 = scheme.equals("transformer_surface_asset");
        }
        long b = tw3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (qq4Var != null) {
            if (qq4Var.G % 180 != 0) {
                pq4 a = qq4Var.a();
                a.z = qq4Var.B;
                a.A = qq4Var.A;
                a.F = 0;
                qq4Var = new qq4(a);
            }
            qq4 qq4Var2 = qq4Var;
            if (z2) {
                i = 4;
            } else {
                String str = qq4Var2.t;
                str.getClass();
                if (rj7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else if (rj7.m(str)) {
                    i = 1;
                } else {
                    qf6.j("MIME type not supported ".concat(str));
                    return;
                }
            }
            this.a.m(this.b, i, qq4Var2, tw3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override
    public final int d() {
        return this.a.h(this.b);
    }

    @Override
    public final int e(Bitmap bitmap, vt2 vt2Var) {
        if (this.a.o(this.b, bitmap, vt2Var)) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void f() {
        this.a.r(this.b);
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean h(long j) {
        return this.a.g(this.b);
    }
}
