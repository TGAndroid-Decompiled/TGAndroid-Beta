package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicLong;
public final class cyc implements ng5 {
    public final dzc a;
    public final int b;
    public final long c;
    public final AtomicLong d = new AtomicLong();

    public cyc(dzc dzcVar, int i, long j) {
        this.a = dzcVar;
        this.b = i;
        this.c = j;
    }

    @Override
    public final Surface a() {
        return this.a.j(this.b);
    }

    @Override
    public final xd3 b() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void c(j04 j04Var, long j, ew4 ew4Var, boolean z) {
        boolean z2;
        int i;
        String scheme;
        b57 b57Var = j04Var.a.b;
        if (b57Var == null || (scheme = b57Var.a.getScheme()) == null) {
            z2 = false;
        } else {
            z2 = scheme.equals("transformer_surface_asset");
        }
        long b = j04Var.b(j);
        AtomicLong atomicLong = this.d;
        if (ew4Var != null) {
            if (ew4Var.G % 180 != 0) {
                dw4 a = ew4Var.a();
                a.z = ew4Var.B;
                a.A = ew4Var.A;
                a.F = 0;
                ew4Var = new ew4(a);
            }
            ew4 ew4Var2 = ew4Var;
            if (z2) {
                i = 4;
            } else {
                String str = ew4Var2.t;
                str.getClass();
                if (ns7.k(str)) {
                    i = 2;
                } else if (str.equals("video/raw")) {
                    i = 3;
                } else if (ns7.m(str)) {
                    i = 1;
                } else {
                    nn6.k("MIME type not supported ".concat(str));
                    return;
                }
            }
            this.a.l(this.b, i, ew4Var2, j04Var.f.b, atomicLong.get() + this.c);
        }
        atomicLong.addAndGet(b);
    }

    @Override
    public final int d() {
        return this.a.g(this.b);
    }

    @Override
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        if (this.a.n(this.b, bitmap, gx2Var)) {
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
