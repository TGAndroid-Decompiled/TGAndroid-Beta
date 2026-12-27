package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
public final class nqa implements maa {
    public final maa a;
    public final int b;
    public long c;
    public final oqa d;

    public nqa(oqa oqaVar, maa maaVar, int i) {
        this.d = oqaVar;
        this.a = maaVar;
        this.b = i;
    }

    @Override
    public final Surface a() {
        return this.a.a();
    }

    @Override
    public final te3 b() {
        return this.a.b();
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(Bitmap bitmap, by2 by2Var) {
        return this.a.e(bitmap, by2Var.a());
    }

    @Override
    public final void f() {
        oqa oqaVar = this.d;
        AtomicInteger atomicInteger = oqaVar.k;
        atomicInteger.decrementAndGet();
        if (oqaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            oqaVar.f.f(new yja(this, (byte) 11));
        }
    }

    @Override
    public final boolean g() {
        maa maaVar = this.a;
        te3 b = maaVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            oqa oqaVar = this.d;
            oqaVar.k.decrementAndGet();
            if (!oqaVar.j()) {
                if (this.b == 1 && oqaVar.p) {
                    i4h.q(maaVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (oqaVar.k.get() == 0) {
                    oqaVar.f.f(new yja(this, (byte) 11));
                }
                return true;
            }
        }
        i4h.q(maaVar.g());
        return true;
    }

    @Override
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
