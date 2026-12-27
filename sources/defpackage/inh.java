package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class inh extends jih {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public inh(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final hnh a(nnh nnhVar) {
        return (hnh) this.d.getAndSet(nnhVar, hnh.d);
    }

    @Override
    public final lnh b(nnh nnhVar) {
        return (lnh) this.c.getAndSet(nnhVar, lnh.c);
    }

    @Override
    public final void c(lnh lnhVar, lnh lnhVar2) {
        this.b.lazySet(lnhVar, lnhVar2);
    }

    @Override
    public final void d(lnh lnhVar, Thread thread) {
        this.a.lazySet(lnhVar, thread);
    }

    @Override
    public final boolean e(nnh nnhVar, hnh hnhVar, hnh hnhVar2) {
        return lih.a(this.d, nnhVar, hnhVar, hnhVar2);
    }

    @Override
    public final boolean f(nnh nnhVar, Object obj, Object obj2) {
        return lih.a(this.e, nnhVar, obj, obj2);
    }

    @Override
    public final boolean g(nnh nnhVar, lnh lnhVar, lnh lnhVar2) {
        return lih.a(this.c, nnhVar, lnhVar, lnhVar2);
    }
}
