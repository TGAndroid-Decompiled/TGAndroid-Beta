package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
public final class eaf implements hd5 {
    public final ebf a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public eaf(ebf ebfVar, int i, long j) {
        this.a = ebfVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override
    public final wb3 b() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void c(jy3 jy3Var, long j, dt4 dt4Var, boolean z) {
        boolean z2;
        int i;
        String scheme;
        iz6 iz6Var = jy3Var.a.b;
        if (iz6Var == null || (scheme = iz6Var.a.getScheme()) == null) {
            z2 = false;
        } else {
            z2 = scheme.equals("transformer_surface_asset");
        }
        long b = jy3Var.b(j);
        AtomicLong atomicLong = this.d;
        if (dt4Var != null) {
            if (dt4Var.G % 180 != 0) {
                ct4 a = dt4Var.a();
                a.z = dt4Var.B;
                a.A = dt4Var.A;
                a.F = 0;
                dt4Var = new dt4(a);
            }
            dt4 dt4Var2 = dt4Var;
            if (z2) {
                i = 4;
            } else {
                String str = dt4Var2.t;
                str.getClass();
                if (sm7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else if (sm7.m(str)) {
                    i = 1;
                } else {
                    ji6.l("MIME type not supported ".concat(str));
                    return;
                }
            }
            this.a.l(this.b, i, dt4Var2, jy3Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override
    public final int d() {
        return this.a.g(this.b);
    }

    @Override
    public final int e(Bitmap bitmap, jv2 jv2Var) {
        if (this.a.n(this.b, bitmap, jv2Var)) {
            return 1;
        }
        return 2;
    }

    @Override
    public final void f() {
        this.a.q(this.b);
    }

    @Override
    public final boolean g() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean h(long j) {
        return this.a.f(this.b);
    }
}
