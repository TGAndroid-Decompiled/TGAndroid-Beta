package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class sof extends rhf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public sof(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final rof a(xof xofVar) {
        return (rof) this.d.getAndSet(xofVar, rof.d);
    }

    @Override
    public final vof b(xof xofVar) {
        return (vof) this.c.getAndSet(xofVar, vof.c);
    }

    @Override
    public final void c(vof vofVar, vof vofVar2) {
        this.b.lazySet(vofVar, vofVar2);
    }

    @Override
    public final void d(vof vofVar, Thread thread) {
        this.a.lazySet(vofVar, thread);
    }

    @Override
    public final boolean e(xof xofVar, rof rofVar, rof rofVar2) {
        return uhf.a(this.d, xofVar, rofVar, rofVar2);
    }

    @Override
    public final boolean f(xof xofVar, Object obj, Object obj2) {
        return uhf.a(this.e, xofVar, obj, obj2);
    }

    @Override
    public final boolean g(xof xofVar, vof vofVar, vof vofVar2) {
        return uhf.a(this.c, xofVar, vofVar, vofVar2);
    }
}
