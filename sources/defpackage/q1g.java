package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
public final class q1g extends kwf {
    public final AtomicReferenceFieldUpdater a;
    public final AtomicReferenceFieldUpdater b;
    public final AtomicReferenceFieldUpdater c;
    public final AtomicReferenceFieldUpdater d;
    public final AtomicReferenceFieldUpdater e;

    public q1g(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.a = atomicReferenceFieldUpdater;
        this.b = atomicReferenceFieldUpdater2;
        this.c = atomicReferenceFieldUpdater3;
        this.d = atomicReferenceFieldUpdater4;
        this.e = atomicReferenceFieldUpdater5;
    }

    @Override
    public final p1g a(v1g v1gVar) {
        return (p1g) this.d.getAndSet(v1gVar, p1g.d);
    }

    @Override
    public final t1g b(v1g v1gVar) {
        return (t1g) this.c.getAndSet(v1gVar, t1g.c);
    }

    @Override
    public final void c(t1g t1gVar, t1g t1gVar2) {
        this.b.lazySet(t1gVar, t1gVar2);
    }

    @Override
    public final void d(t1g t1gVar, Thread thread) {
        this.a.lazySet(t1gVar, thread);
    }

    @Override
    public final boolean e(v1g v1gVar, p1g p1gVar, p1g p1gVar2) {
        return lwf.a(this.d, v1gVar, p1gVar, p1gVar2);
    }

    @Override
    public final boolean f(v1g v1gVar, Object obj, Object obj2) {
        return lwf.a(this.e, v1gVar, obj, obj2);
    }

    @Override
    public final boolean g(v1g v1gVar, t1g t1gVar, t1g t1gVar2) {
        return lwf.a(this.c, v1gVar, t1gVar, t1gVar2);
    }
}
