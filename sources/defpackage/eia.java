package defpackage;

import android.graphics.Bitmap;
import android.view.Surface;
import java.util.concurrent.atomic.AtomicInteger;
public final class eia implements q2a {
    public final q2a a;
    public final int b;
    public long c;
    public final fia d;

    public eia(fia fiaVar, q2a q2aVar, int i) {
        this.d = fiaVar;
        this.a = q2aVar;
        this.b = i;
    }

    @Override
    public final Surface a() {
        return this.a.a();
    }

    @Override
    public final xb3 b() {
        return this.a.b();
    }

    @Override
    public final int d() {
        return this.a.d();
    }

    @Override
    public final int e(Bitmap bitmap, kv2 kv2Var) {
        return this.a.e(bitmap, kv2Var.a());
    }

    @Override
    public final void f() {
        fia fiaVar = this.d;
        AtomicInteger atomicInteger = fiaVar.k;
        atomicInteger.decrementAndGet();
        if (fiaVar.j()) {
            this.a.f();
        } else if (atomicInteger.get() == 0) {
            fiaVar.f.f(new l8a(this, (byte) 16));
        }
    }

    @Override
    public final boolean g() {
        q2a q2aVar = this.a;
        xb3 b = q2aVar.b();
        b.getClass();
        if (b.isEndOfStream()) {
            fia fiaVar = this.d;
            fiaVar.k.decrementAndGet();
            if (!fiaVar.j()) {
                if (this.b == 1 && fiaVar.p) {
                    wyh.q(q2aVar.g());
                } else {
                    b.clear();
                    b.e = 0L;
                }
                if (fiaVar.k.get() == 0) {
                    fiaVar.f.f(new l8a(this, (byte) 16));
                }
                return true;
            }
        }
        wyh.q(q2aVar.g());
        return true;
    }

    @Override
    public final boolean h(long j) {
        return this.a.h(j);
    }
}
