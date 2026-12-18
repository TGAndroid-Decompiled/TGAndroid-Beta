package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
public final class epa implements g9a {
    public final g9a a;
    public final int b;
    public long c;
    public final fpa d;

    public epa(fpa fpaVar, g9a g9aVar, int i) {
        this.d = fpaVar;
        this.a = g9aVar;
        this.b = i;
    }

    @Override
    public final Surface a() {
        return this.a.a();
    }

    @Override
    public final xd3 b() {
        return this.a.b();
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(Bitmap bitmap, gx2 gx2Var) {
        return this.a.e(bitmap, gx2Var.a());
    }

    @Override
    public final void f() {
        fpa fpaVar = this.d;
        AtomicInteger atomicInteger = fpaVar.k;
        atomicInteger.decrementAndGet();
        if (fpaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            fpaVar.f.f(new cla(this, (byte) 7));
        }
    }

    @Override
    public final boolean g() {
        g9a g9aVar = this.a;
        xd3 b = g9aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            fpa fpaVar = this.d;
            fpaVar.k.decrementAndGet();
            if (!fpaVar.j()) {
                if (this.b == 1 && fpaVar.p) {
                    nif.q(g9aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (fpaVar.k.get() == 0) {
                    fpaVar.f.f(new cla(this, (byte) 7));
                }
                return true;
            }
        }
        nif.q(g9aVar.g());
        return true;
    }

    @Override
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
