package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
public final class tje implements lh5 {
    public final tke a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public tje(tke tkeVar, int i, long j) {
        this.a = tkeVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override
    public final te3 b() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void c(l14 l14Var, long j, cx4 cx4Var, boolean z) {
        boolean z2;
        int i;
        String scheme;
        g67 g67Var = l14Var.a.b;
        if (g67Var == null || (scheme = g67Var.a.getScheme()) == null) {
            z2 = false;
        } else {
            z2 = scheme.equals("transformer_surface_asset");
        }
        long b = l14Var.b(j);
        AtomicLong atomicLong = this.d;
        if (cx4Var != null) {
            if (cx4Var.G % 180 != 0) {
                bx4 a = cx4Var.a();
                a.z = cx4Var.B;
                a.A = cx4Var.A;
                a.F = 0;
                cx4Var = new cx4(a);
            }
            cx4 cx4Var2 = cx4Var;
            if (z2) {
                i = 4;
            } else {
                String str = cx4Var2.t;
                str.getClass();
                if (vt7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else if (vt7.m(str)) {
                    i = 1;
                } else {
                    po6.j("MIME type not supported ".concat(str));
                    return;
                }
            }
            this.a.l(this.b, i, cx4Var2, l14Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override
    public final int d() {
        return this.a.g(this.b);
    }

    @Override
    public final int e(Bitmap bitmap, by2 by2Var) {
        if (this.a.n(this.b, bitmap, by2Var)) {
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
