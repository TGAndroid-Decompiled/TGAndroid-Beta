package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class t2g extends pxf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public t2g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final s2g a(y2g y2gVar) {
        return (s2g) this.d.getAndSet(y2gVar, s2g.d);
    }

    @Override
    public final w2g b(y2g y2gVar) {
        return (w2g) this.c.getAndSet(y2gVar, w2g.c);
    }

    @Override
    public final void c(w2g w2gVar, w2g w2gVar2) {
        this.b.lazySet(w2gVar, w2gVar2);
    }

    @Override
    public final void d(w2g w2gVar, Thread thread) {
        this.a.lazySet(w2gVar, thread);
    }

    @Override
    public final boolean e(y2g y2gVar, s2g s2gVar, s2g s2gVar2) {
        return rxf.a(this.d, y2gVar, s2gVar, s2gVar2);
    }

    @Override
    public final boolean f(y2g y2gVar, Object obj, Object obj2) {
        return rxf.a(this.e, y2gVar, obj, obj2);
    }

    @Override
    public final boolean g(y2g y2gVar, w2g w2gVar, w2g w2gVar2) {
        return rxf.a(this.c, y2gVar, w2gVar, w2gVar2);
    }
}
