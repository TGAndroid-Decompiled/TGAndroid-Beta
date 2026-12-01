package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class ulf extends pef {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public ulf(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final tlf a(zlf zlfVar) {
        return (tlf) this.d.getAndSet(zlfVar, tlf.d);
    }

    @Override
    public final xlf b(zlf zlfVar) {
        return (xlf) this.c.getAndSet(zlfVar, xlf.c);
    }

    @Override
    public final void c(xlf xlfVar, xlf xlfVar2) {
        this.b.lazySet(xlfVar, xlfVar2);
    }

    @Override
    public final void d(xlf xlfVar, Thread thread) {
        this.a.lazySet(xlfVar, thread);
    }

    @Override
    public final boolean e(zlf zlfVar, tlf tlfVar, tlf tlfVar2) {
        return ref.a(this.d, zlfVar, tlfVar, tlfVar2);
    }

    @Override
    public final boolean f(zlf zlfVar, Object obj, Object obj2) {
        return ref.a(this.e, zlfVar, obj, obj2);
    }

    @Override
    public final boolean g(zlf zlfVar, xlf xlfVar, xlf xlfVar2) {
        return ref.a(this.c, zlfVar, xlfVar, xlfVar2);
    }
}
